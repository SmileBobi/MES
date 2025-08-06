package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.PreProcessTraceabilityOutInfo;
import cn.com.pinai.center.bean.dataobject.AppearanceCheckDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.FilmApplicationResponseCode;
import cn.com.pinai.center.constant.PreProcessTypeConstant;
import cn.com.pinai.center.converter.AppearanceCheckConverter;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.AppearanceCheckService;
import cn.com.pinai.center.service.ITCuRecordsService;
import cn.com.pinai.center.service.ITPiRecordsService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
* <p>
* 外形校验记录表 服务实现类
* </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
@Service
public class AppearanceCheckServiceImpl implements AppearanceCheckService {

    @Resource
    private AppearanceCheckRepository appearanceCheckRepository;

    @Resource
    private PunchShapeRepository punchShapeRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private CuLabelRepository cuLabelRepository;

    @Resource
    private OspRepository ospRepository;

    @Resource
    private HotPressingRepository hotPressingRepository;

    @Resource
    private FilmApplicationRepository filmApplicationRepository;

    @Resource
    private ITPiRecordsService itPiRecordsService;

    @Resource
    private ITCuRecordsService itCuRecordsService;

    @Resource
    private AppearanceCheckConverter appearanceCheckConverter;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;


    @Override
    @Transactional
    public List<AppearanceCheckEntity> add(AppearanceCheckEntity appearanceCheckEntity, List<CuDataEntity> dataEntities) {
        List<String> list = new ArrayList<>();
        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel())){
            list.add(appearanceCheckEntity.getFilmTurnoverLabel());
        }
        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel2())){
            list.add(appearanceCheckEntity.getFilmTurnoverLabel2());
        }
        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel3())){
            list.add(appearanceCheckEntity.getFilmTurnoverLabel3());
        }
        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel4())){
            list.add(appearanceCheckEntity.getFilmTurnoverLabel4());
        }
        Assert.isFalse(hasDuplicates(list), BasicDataResponseCode.FILM_TURNOVER_LABEL_REPEAT);


        List<PunchShapeEntity> punchShapeEntities = check(appearanceCheckEntity);

        Integer turnoverQuantity = 0;
        for (PunchShapeEntity punchShapeEntity : punchShapeEntities) {
            turnoverQuantity = turnoverQuantity + punchShapeEntity.getTurnoverQuantity();
        }
        List<AppearanceCheckEntity> appearanceCheckEntities = new ArrayList<>();
        String classes = (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "白" : "夜";
        String batchNumber = DateUtil.format(new Date(), "yyyyMMdd");
        String date = DateUtil.format(new Date(), "yyyy-MM-dd");
        for (CuDataEntity dataEntity: dataEntities) {
            Assert.isFalse(dataEntity.getTurnoverNum() > turnoverQuantity, FilmApplicationResponseCode.CU_TURNOVER_NUM_ERROR,dataEntity.getCuType(),turnoverQuantity);

            //工单号/产品料号/数量(OK数量)/批次号/三位流水号
            String codePrefix = appearanceCheckEntity.getOrderId() + "/" + appearanceCheckEntity.getMaterialCode() + "/" + dataEntity.getTurnoverNum() + "/" + batchNumber;

            AppearanceCheckEntity checkEntity = ObjectUtil.clone(appearanceCheckEntity);
            //流水号
            SerialNumCacheEntity serialNumCache= reportMsgCacheService.getSerialNum(appearanceCheckEntity.getOrderId(), batchNumber);
            Integer serialNum = null;
            if(ObjectUtil.isNotNull(serialNumCache)){
                serialNum = serialNumCache.getSerialNum() + 1;
                serialNumCache.setSerialNum(serialNum);
                reportMsgCacheService.setSerialNum(appearanceCheckEntity.getOrderId(), batchNumber,serialNumCache);
            }else{
                serialNum = 1;
                SerialNumCacheEntity serialNumCacheEntity = new SerialNumCacheEntity();
                serialNumCacheEntity.setSerialNum(serialNum);
                reportMsgCacheService.setSerialNum(appearanceCheckEntity.getOrderId(), batchNumber,serialNumCacheEntity);
            }
            reportMsgCacheService.expireSerialNum(appearanceCheckEntity.getOrderId(), batchNumber, 864000L);
            String format = String.format("%03d", serialNum);
            checkEntity.setTurnoverLabel(codePrefix + "/" + format);
            checkEntity.setCu(dataEntity.getCuType());
            checkEntity.setShift(classes);
            checkEntity.setTurnoverNum(dataEntity.getTurnoverNum());
            checkEntity.setUseNum(0);
            checkEntity.setBatchNumber(batchNumber);
            checkEntity.setDate(date);
            appearanceCheckEntities.add(checkEntity);
        }
        appearanceCheckRepository.addBatch(appearanceCheckEntities);
        //更新冲外形记录表中对应贴膜周转标签的使用数量=周转数量
        for (PunchShapeEntity punchShapeEntity : punchShapeEntities) {
            punchShapeRepository.updateUseNum(punchShapeEntity.getFilmApplicationLabel(),punchShapeEntity.getTurnoverQuantity());
        }
        return appearanceCheckEntities;
    }

    public static <T> boolean hasDuplicates(List<T> list) {
        Set<T> set = new HashSet<>(list);
        return set.size() != list.size();
    }

    @Override
    public void edit(AppearanceCheckEntity appearanceCheckEntity) {
        appearanceCheckRepository.edit(appearanceCheckEntity);
    }

    @Override
    public PageResult<AppearanceCheckEntity> pageQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity, PageQueryEntity
    pageQueryEntity) {
        if (StrUtil.isNotBlank(appearanceCheckQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), appearanceCheckQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                appearanceCheckQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<AppearanceCheckEntity> pageResult = appearanceCheckRepository.pageQuery(appearanceCheckQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        List<AppearanceCheckEntity> result = pageResult.getData();
        for (AppearanceCheckEntity entity:
                result) {
            entity.setCuName("Cu" + entity.getCu());
        }
        return pageResult;
    }

    @Override
    public List<AppearanceCheckEntity> listQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(appearanceCheckQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), appearanceCheckQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                appearanceCheckQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<AppearanceCheckEntity> pageResult = appearanceCheckRepository.listQuery(appearanceCheckQueryEntity);
        InjectRelation.inject(pageResult);
        for (AppearanceCheckEntity entity:
                pageResult) {
            entity.setCuName("Cu" + entity.getCu());
        }
        return pageResult;
    }

    @Override
    public List<PunchShapeEntity> check(AppearanceCheckEntity appearanceCheckEntity) {
        String[] split = appearanceCheckEntity.getFilmTurnoverLabel().split("/");
        Assert.isTrue(split.length == 5, BasicDataResponseCode.FILM_TURNOVER_LABEL_NON_COMPLIANT);

        Assert.isTrue(split[1].contains(appearanceCheckEntity.getMaterialCode()), BasicDataResponseCode.FILM_TURNOVER_LABEL_ERROR_1);

        Assert.isTrue(split[0].equals(appearanceCheckEntity.getOrderId()), BasicDataResponseCode.FILM_TURNOVER_LABEL_ERROR_2);
        List<PunchShapeEntity> punchShapeEntities = new ArrayList<>();
        PunchShapeEntity punchShapeEntity = filmTurnoverLabelCheck(appearanceCheckEntity.getFilmTurnoverLabel(),appearanceCheckEntity.getMaterialCode(),appearanceCheckEntity.getCu());
        punchShapeEntities.add(punchShapeEntity);
        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel2())){
            PunchShapeEntity punchShapeEntity2 =filmTurnoverLabelCheck(appearanceCheckEntity.getFilmTurnoverLabel2(),appearanceCheckEntity.getMaterialCode(),appearanceCheckEntity.getCu());
            punchShapeEntities.add(punchShapeEntity2);
        }

        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel3())){
            PunchShapeEntity punchShapeEntity3 =filmTurnoverLabelCheck(appearanceCheckEntity.getFilmTurnoverLabel3(),appearanceCheckEntity.getMaterialCode(),appearanceCheckEntity.getCu());
            punchShapeEntities.add(punchShapeEntity3);
        }

        if(!StringUtils.isNullOrEmpty(appearanceCheckEntity.getFilmTurnoverLabel4())){
            PunchShapeEntity punchShapeEntity4 =filmTurnoverLabelCheck(appearanceCheckEntity.getFilmTurnoverLabel4(),appearanceCheckEntity.getMaterialCode(),appearanceCheckEntity.getCu());
            punchShapeEntities.add(punchShapeEntity4);
        }
        return punchShapeEntities;
    }

    public PunchShapeEntity filmTurnoverLabelCheck(String filmTurnoverLabel,String materialCode,Integer cu) {
        PunchShapeEntity punchShapeEntity = punchShapeRepository.getOneByTurnoverLabel(filmTurnoverLabel);
        Assert.notNull(punchShapeEntity,FilmApplicationResponseCode.PUNCH_SHAPE_NOT_EXIST);
        //判断贴膜周转标签打印时间到当前时间是否超48H,如超出，报错：该标签已超出48H，不可使用
        Date currentTime = new Date();
        long diffInMilliseconds = currentTime.getTime() - punchShapeEntity.getCreateTime().getTime();
//        long diffInHours = diffInMilliseconds / (60 * 60 * 1000);
        //Assert.isFalse(diffInHours > 48, FilmApplicationResponseCode.LABEL_EXCEEDING_TIME);
        //判断贴膜周转标签是否是48H内 并且 周转数量-使用数量>0 并且标签打印时间是最早的周转标签，如不是，报错：该周转标签不符合先进先出规则
//        List<PunchShapeEntity> list = punchShapeRepository.listByConditions(punchShapeEntity.getOrderId(), punchShapeEntity.getMaterialCode());
        if(!punchShapeEntity.getMaterialCode().equals("KYCPWJ02576")&&!punchShapeEntity.getMaterialCode().equals("KYCPWJ02577")&&!punchShapeEntity.getMaterialCode().equals("KYCPWJ02576-KYCPWJ02577")){
            Assert.isFalse(punchShapeEntity.getTurnoverQuantity() - punchShapeEntity.getUseCount() <= 0, FilmApplicationResponseCode.TURNOVER_QUANTITY_IS_USED);
        }else{
            List<AppearanceCheckDO> checkDoList = appearanceCheckRepository.getOneByFilmTurnoverLabelAndMaterialCode(filmTurnoverLabel,materialCode,cu);
            Assert.isTrue(CollectionUtils.isEmpty(checkDoList), FilmApplicationResponseCode.TURNOVER_QUANTITY_IS_USED);
        }
        //Assert.notEmpty(list, FilmApplicationResponseCode.LABEL_NOT_EXIST);
//        Assert.isFalse(list.get(0).getCreateTime().getTime() != punchShapeEntity.getCreateTime().getTime(), FilmApplicationResponseCode.LABEL_ERROR_RULE);
        return punchShapeEntity;
    }

    @Override
    public List<PreProcessTraceabilityOutInfo> preProcessTraceability(String materialProductionCode) {
        //cu标签表查询数据
        CuLabelEntity cuLabelEntity = cuLabelRepository.getByMaterialProductionCode(materialProductionCode);

        if (ObjectUtil.isNull(cuLabelEntity)){
            return null;
        }

        if(StringUtils.isNullOrEmpty(cuLabelEntity.getCu1())
                && StringUtils.isNullOrEmpty(cuLabelEntity.getCu2())
                && StringUtils.isNullOrEmpty(cuLabelEntity.getCu3())
                && StringUtils.isNullOrEmpty(cuLabelEntity.getCu4())
                && StringUtils.isNullOrEmpty(cuLabelEntity.getCu5())
                && StringUtils.isNullOrEmpty(cuLabelEntity.getCu6())
                && StringUtils.isNullOrEmpty(cuLabelEntity.getCu7())){
            return null;
        }

        List<AppearanceCheckEntity> appearanceCheckEntities = new ArrayList<>();

        //冲外形校验cu标签查询
        //cu1
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu1())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu1(), 1);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        //cu2
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu2())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu2(), 2);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        //cu3
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu3())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu3(), 3);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        //cu4
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu4())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu4(), 4);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        //cu5
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu5())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu5(), 5);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        //cu6
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu6())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu6(), 6);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        //cu7
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu7())){
            AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabelEntity.getCu7(), 7);
            InjectRelation.injectOn(appearanceCheckEntity, AppearanceCheckEntity::getCreateUser);
            if(ObjectUtil.isNotNull(appearanceCheckEntity)){
                appearanceCheckEntities.add(appearanceCheckEntity);
            }
        }

        if(appearanceCheckEntities.size() <= 0){
            return null;
        }

        List<PreProcessTraceabilityOutInfo> outInfos = new ArrayList<>();
        for (AppearanceCheckEntity entity : appearanceCheckEntities){
            PreProcessTraceabilityOutInfo outInfo = appearanceCheckConverter.appearanceCheckEntityToOutInfo(entity);
            outInfo.setMaterialProductionCode(materialProductionCode);
            outInfo.setCuName("Cu" + entity.getCu());
            outInfo.setSiteType(PreProcessTypeConstant.APPEARANCE_CHECK);
            outInfos.add(outInfo);
        }

        //冲外形查询
        AppearanceCheckEntity appearanceCheckEntity = appearanceCheckEntities.get(0);
        String filmTurnoverLabel = appearanceCheckEntity.getFilmTurnoverLabel();
        PunchShapeEntity punchShapeEntity = punchShapeRepository.getOneByTurnoverLabel(filmTurnoverLabel);
        InjectRelation.injectOn(punchShapeEntity, PunchShapeEntity::getCreateUser);
        PreProcessTraceabilityOutInfo punchShapeEntityOutInfo = appearanceCheckConverter.punchShapeEntityToOutInfo(punchShapeEntity);
        punchShapeEntityOutInfo.setSiteType(PreProcessTypeConstant.PUNCH_SHAPE);
        punchShapeEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(punchShapeEntityOutInfo);

        //OSP查询
        OspEntity ospEntity = ospRepository.getOneByTurnoverLabel(filmTurnoverLabel);
        InjectRelation.injectOn(ospEntity, OspEntity::getCreateUser);
        PreProcessTraceabilityOutInfo ospEntityOutInfo = appearanceCheckConverter.ospEntityToOutInfo(ospEntity);
        ospEntityOutInfo.setSiteType(PreProcessTypeConstant.OSP);
        ospEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(ospEntityOutInfo);

        //热压
        HotPressingEntity hotPressingEntity = hotPressingRepository.getOneByTurnoverLabel(filmTurnoverLabel);
        InjectRelation.injectOn(hotPressingEntity, HotPressingEntity::getCreateUser);
        PreProcessTraceabilityOutInfo hotPressingEntityOutInfo = appearanceCheckConverter.hotPressingEntityToOutInfo(hotPressingEntity);
        hotPressingEntityOutInfo.setSiteType(PreProcessTypeConstant.HOT_PRESSING);
        hotPressingEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(hotPressingEntityOutInfo);

        //贴膜
        FilmApplicationEntity filmApplicationEntity = filmApplicationRepository.getOneByTurnoverLabel(filmTurnoverLabel);
        InjectRelation.injectOn(filmApplicationEntity, FilmApplicationEntity::getCreateUser);
        PreProcessTraceabilityOutInfo filmApplicationEntityOutInfo = appearanceCheckConverter.filmApplicationEntityToOutInfo(filmApplicationEntity);
        filmApplicationEntityOutInfo.setSiteType(PreProcessTypeConstant.FILM_APPLICATION);
        filmApplicationEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(filmApplicationEntityOutInfo);

        //冲Pi膜
        //PI正膜标签
        String piPositiveLabel = filmApplicationEntity.getPiPositiveLabel();
        //PI反膜标签
        String piNegativeLabel = filmApplicationEntity.getPiNegativeLabel();

        PiRecordsEntity piPositiveLabelRecordEntity = itPiRecordsService.getOneByTurnoverLabel(piPositiveLabel);
        InjectRelation.injectOn(piPositiveLabelRecordEntity, PiRecordsEntity::getCreateUser);
        PiRecordsEntity piNegativeLabelRecordEntity = itPiRecordsService.getOneByTurnoverLabel(piNegativeLabel);
        InjectRelation.injectOn(piNegativeLabelRecordEntity, PiRecordsEntity::getCreateUser);

        PreProcessTraceabilityOutInfo piPositiveLabelRecordEntityOutInfo = appearanceCheckConverter.piRecordsEntityToOutInfo(piPositiveLabelRecordEntity);
        piPositiveLabelRecordEntityOutInfo.setSiteType(PreProcessTypeConstant.PI_RECORDS);
        piPositiveLabelRecordEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(piPositiveLabelRecordEntityOutInfo);

        PreProcessTraceabilityOutInfo piNegativeLabelRecordEntityOutInfo = appearanceCheckConverter.piRecordsEntityToOutInfo(piNegativeLabelRecordEntity);
        piNegativeLabelRecordEntityOutInfo.setSiteType(PreProcessTypeConstant.PI_RECORDS);
        piNegativeLabelRecordEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(piNegativeLabelRecordEntityOutInfo);

        //冲cu
        CuRecordsEntity cuRecordsEntity = itCuRecordsService.getOneByTurnoverLabel(filmApplicationEntity.getCuLabel());
        InjectRelation.injectOn(cuRecordsEntity, CuRecordsEntity::getCreateUser);
        PreProcessTraceabilityOutInfo cuRecordsEntityOutInfo = appearanceCheckConverter.cuRecordsEntityToOutInfo(cuRecordsEntity);
        cuRecordsEntityOutInfo.setSiteType(PreProcessTypeConstant.CU_RECORDS);
        cuRecordsEntityOutInfo.setMaterialProductionCode(materialProductionCode);
        outInfos.add(cuRecordsEntityOutInfo);

        return outInfos;
    }
}