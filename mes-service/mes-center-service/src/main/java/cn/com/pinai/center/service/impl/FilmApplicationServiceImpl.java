package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.FilmApplicationAddReq;
import cn.com.pinai.center.bean.api.req.FilmApplicationCheckReq;
import cn.com.pinai.center.bean.dataobject.TCuRecords;
import cn.com.pinai.center.bean.dataobject.TPiRecords;
import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationLabelEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationLabelReturnEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationQueryEntity;
import cn.com.pinai.center.constant.FilmApplicationResponseCode;
import cn.com.pinai.center.converter.FilmApplicationConverter;
import cn.com.pinai.center.mapper.FilmApplicationMapper;
import cn.com.pinai.center.repository.FilmApplicationRepository;
import cn.com.pinai.center.service.FilmApplicationService;
import cn.com.pinai.center.service.ITCuRecordsService;
import cn.com.pinai.center.service.ITPiRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.netty.util.internal.StringUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FilmApplicationServiceImpl implements FilmApplicationService {

    @Resource
    private FilmApplicationRepository filmApplicationRepository;

    @Resource
    private ITCuRecordsService cuService;

    @Resource
    private ITPiRecordsService piService;

    @Resource
    private FilmApplicationConverter filmApplicationConverter;

    @Resource
    private UserFeign userFeign;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private FilmApplicationMapper tFilmApplicationMapper;

    @Override
    public FilmApplicationLabelReturnEntity labelPrint(FilmApplicationAddReq req) {
        FilmApplicationLabelReturnEntity returnEntity = new FilmApplicationLabelReturnEntity();
        // 1、验证Cu剩余数量是否数量为0，如是，提示：请先更换Cu标签
        // 2、验证正膜剩余数量、反膜剩余数量是否存在数量为0的，如存在，提示：请先更换Pi膜标签
        Assert.isFalse(req.getCuSurplusQuantity() <= 0, FilmApplicationResponseCode.CHANGE_CU_LABEL);
        Assert.isFalse(req.getPositiveSurplusQuantity() <= 0 || req.getNegativeSurplusQuantity() <= 0, FilmApplicationResponseCode.CHANGE_CU_LABEL);
        // 打印标签数量
        int printQuantity = (int) Math.ceil((double)req.getProductQuantity() / req.getStandardTurnoverQuantity());
        // 尾数
        int mantissa = req.getProductQuantity() % req.getStandardTurnoverQuantity();
        String date = DateUtil.format(new Date(), "yyyy-MM-dd");
        String batchNumber = DateUtil.format(new Date(), "yyyyMMdd");
        FilmApplicationEntity filmApplicationEntity = filmApplicationConverter.filmApplicationAddToEntity(req);
        String classes = (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "白" : "夜";
        filmApplicationEntity.setClasses(classes);
        List<FilmApplicationEntity> filmApplicationList = new ArrayList<>();
        List<FilmApplicationLabelEntity> labelList = new ArrayList<>();
        FilmApplicationLabelEntity entity = new FilmApplicationLabelEntity();
        entity.setOrderId(req.getOrderId());
        entity.setMaterialCode(req.getMaterialCode());
        entity.setQuantity(req.getStandardTurnoverQuantity());
        entity.setDate(date);
        entity.setBatchNumber(batchNumber);
        for (int i = 1; i <= printQuantity; i++) {
            if (mantissa != 0 && i != 1 && i == printQuantity) {
                entity.setQuantity(mantissa);
            }
            FilmApplicationLabelEntity labelEntity = ObjectUtil.clone(entity);
            if(labelEntity.getMaterialCode().equals("KYCPWJ02576")||labelEntity.getMaterialCode().equals("KYCPWJ02577")){
                labelEntity.setMaterialCode("KYCPWJ02576-KYCPWJ02577");
            }
            String codePrefix = labelEntity.getOrderId() + "/" + labelEntity.getMaterialCode() + "/" + labelEntity.getQuantity() + "/" + labelEntity.getBatchNumber();
            labelEntity.setCode(codePrefix + "/" + idGenerator.getFilmLabel(req.getOrderId(), batchNumber));
            labelList.add(labelEntity);

            FilmApplicationEntity applicationEntity = ObjectUtil.clone(filmApplicationEntity);
            applicationEntity.setTurnoverQuantity(labelEntity.getQuantity());
            applicationEntity.setTurnoverLabel(labelEntity.getCode());
            if(labelEntity.getMaterialCode().equals("KYCPWJ02576-KYCPWJ02577")){
                applicationEntity.setMaterialCode("KYCPWJ02576-KYCPWJ02577");
            }
            filmApplicationList.add(applicationEntity);
        }
        // Cu剩余数量、正膜剩余数量、反膜剩余数量均需减去生产数量，同时重新计算已报工数量、更新冲Cu记录表、冲Pi膜记录表中对应标签的使用数量（+=生产数量）
        TCuRecords cuRecords = cuService.getOne(new LambdaQueryWrapper<TCuRecords>().eq(TCuRecords::getTurnoverLabel, req.getCuLabel()));
        cuService.update(new LambdaUpdateWrapper<TCuRecords>().eq(TCuRecords::getId, cuRecords.getId()).set(TCuRecords::getUsedNumber, cuRecords.getUsedNumber() + req.getProductQuantity()));
        TPiRecords piPositiveRecords = piService.getOne(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getTurnoverLabel, req.getPiPositiveLabel()));
        piService.update(new LambdaUpdateWrapper<TPiRecords>().eq(TPiRecords::getId, piPositiveRecords.getId()).set(TPiRecords::getUsedNumber, piPositiveRecords.getUsedNumber() + req.getProductQuantity()));
        TPiRecords piNegativeRecords = piService.getOne(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getTurnoverLabel, req.getPiNegativeLabel()));
        piService.update(new LambdaUpdateWrapper<TPiRecords>().eq(TPiRecords::getId, piNegativeRecords.getId()).set(TPiRecords::getUsedNumber, piNegativeRecords.getUsedNumber() + req.getProductQuantity()));
        // 生成贴膜记录
        filmApplicationRepository.addBatch(filmApplicationList);
        returnEntity.setList(labelList);
        List<FilmApplicationEntity> list = filmApplicationRepository.listByOrderId(req.getOrderId());
        returnEntity.setReportCount(list.stream().mapToInt(FilmApplicationEntity::getTurnoverQuantity).sum());
        returnEntity.setCuSurplusQuantity(req.getCuSurplusQuantity() - req.getProductQuantity());
        returnEntity.setPositiveSurplusQuantity(req.getPositiveSurplusQuantity() - req.getProductQuantity());
        returnEntity.setNegativeSurplusQuantity(req.getNegativeSurplusQuantity() - req.getProductQuantity());
        return returnEntity;
    }

    @Override
    public Long checkCu(FilmApplicationCheckReq req) {
        // 1、扫描完成后，根据订单物料编码、Cu周转标签中的料号进行验证，一致则通过(如不一致，报错：该Cu周转标签不属于该成品Cu原料)；
        TCuRecords cuRecords = cuService.getOne(new LambdaQueryWrapper<TCuRecords>().eq(TCuRecords::getTurnoverLabel, req.getCuLabel()));
        Assert.notNull(cuRecords, FilmApplicationResponseCode.CU_LABEL_NOT_EXIST, req.getCuLabel());
        Assert.isTrue(req.getMaterialCode().equals(cuRecords.getMaterialCode()), FilmApplicationResponseCode.CU_LABEL_ERROR_MATERIAL_CODE);
        // 2、验证该Cu周转标签的订单是否与当前选择的订单一致，如不一致：验证该Cu周转标签是否允许跨订单使用，如不允许：报错：该Cu周转标签不允许跨订单使用
        if (!req.getOrderId().equals(cuRecords.getOrderId())) {
            Assert.isTrue("1".equals(cuRecords.getCrossOrder()), FilmApplicationResponseCode.CU_LABEL_ERROR_ORDER);
        }
        // 3、判断Cu周转标签打印时间到当前时间是否超48H,如超出，报错：该标签已超出48H，不可使用
        Date currentTime = new Date();
        long diffInMilliseconds = currentTime.getTime() - cuRecords.getCreateTime().getTime();
        long diffInHours = diffInMilliseconds / (60 * 60 * 1000);
        //Assert.isFalse(diffInHours > 48, FilmApplicationResponseCode.LABEL_EXCEEDING_TIME);
        // 4、判断Cu周转标签是否是48H内 并且 周转数量-使用数量>0 并且标签打印时间是最早的周转标签，如不是，报错：该周转标签不符合先进先出规则
        // 5、Cu剩余数量：当前Cu标签周转数量-使用数量
//        List<TCuRecords> list = cuService.list(new LambdaQueryWrapper<TCuRecords>().eq(TCuRecords::getOrderId, cuRecords.getOrderId()).eq(TCuRecords::getMaterialCode, cuRecords.getMaterialCode()).apply("(turnover_quantity - used_number > 0) and create_time >= DATE_SUB(NOW(), INTERVAL 48 HOUR) ").orderByAsc(TCuRecords::getId));
        Double quantity = cuRecords.getTurnoverQuantity() - cuRecords.getUsedNumber();
        Assert.isFalse(quantity <= 0, FilmApplicationResponseCode.TURNOVER_QUANTITY_IS_USED);
        //Assert.notEmpty(list, FilmApplicationResponseCode.LABEL_NOT_EXIST);
//        if (CollectionUtil.isNotEmpty(list)) {
//            Assert.isFalse(list.get(0).getCreateTime().getTime() != cuRecords.getCreateTime().getTime(), FilmApplicationResponseCode.LABEL_ERROR_RULE);
//        }
        return Math.round(quantity);
    }

    /**
     * A:正膜B:反膜
     *
     * @param req
     * @return
     */
    @Override
    public Long checkPi(FilmApplicationCheckReq req) {
        TPiRecords piRecords = null;
        if ("A".equals(req.getPiType())) {
            piRecords = piService.getOne(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getTurnoverLabel, req.getPiPositiveLabel()).eq(TPiRecords::getPiType, req.getPiType()));
            // 1、扫描完成后，验证该Pi膜周转标签的Pi膜类别是否为正膜，如不是，报错：请扫描正膜标签
            Assert.notNull(piRecords, FilmApplicationResponseCode.SCAN_PI_POSITIVE_LABEL, req.getPiPositiveLabel());
            // 2、扫描完成后，根据订单物料编码、Pi正膜周转标签中的料号进行验证，一致则通过(如不一致，报错：该Pi正膜周转标签不属于该成品Pi膜原料)；
            Assert.isTrue(req.getMaterialCode().equals(piRecords.getMaterialCode()), FilmApplicationResponseCode.PI_POSITIVE_LABEL_ERROR_MATERIAL_CODE);
            // 3、验证该Pi正膜周转标签的订单是否与当前选择的订单一致，如不一致：验证该Pi正膜周转标签是否允许跨订单使用，如不允许：报错：该Pi正膜周转标签不允许跨订单使用
            if (!req.getOrderId().equals(piRecords.getOrderId())) {
                Assert.isTrue("1".equals(piRecords.getCrossOrder()), FilmApplicationResponseCode.PI_POSITIVE_LABEL_ERROR_ORDER);
            }
        } else {
            piRecords = piService.getOne(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getTurnoverLabel, req.getPiNegativeLabel()).eq(TPiRecords::getPiType, req.getPiType()));
            // 1、扫描完成后，验证该Pi膜周转标签的Pi膜类别是否为正膜，如不是，报错：请扫描正膜标签
            Assert.notNull(piRecords, FilmApplicationResponseCode.SCAN_PI_NEGATIVE_LABEL, req.getPiPositiveLabel());
            // 2、扫描完成后，根据订单物料编码、Pi正膜周转标签中的料号进行验证，一致则通过(如不一致，报错：该Pi正膜周转标签不属于该成品Pi膜原料)；
            Assert.isTrue(req.getMaterialCode().equals(piRecords.getMaterialCode()), FilmApplicationResponseCode.PI_NEGATIVE_LABEL_ERROR_MATERIAL_CODE);
            // 3、验证该Pi正膜周转标签的订单是否与当前选择的订单一致，如不一致：验证该Pi正膜周转标签是否允许跨订单使用，如不允许：报错：该Pi正膜周转标签不允许跨订单使用
            if (!req.getOrderId().equals(piRecords.getOrderId())) {
                Assert.isTrue("1".equals(piRecords.getCrossOrder()), FilmApplicationResponseCode.PI_NEGATIVE_LABEL_ERROR_ORDER);
            }
        }
        // 4、判断Pi正反膜周转标签打印时间到当前时间是否超48H,如超出，报错：该标签已超出48H，不可使用
        Date currentTime = new Date();
        long diffInMilliseconds = currentTime.getTime() - piRecords.getCreateTime().getTime();
        long diffInHours = diffInMilliseconds / (60 * 60 * 1000);
        //Assert.isFalse(diffInHours > 48, FilmApplicationResponseCode.LABEL_EXCEEDING_TIME);
        // 5、判断Pi正反膜周转标签是否是48H内 并且 周转数量-使用数量>0 并且标签打印时间是最早的正膜周转标签，如不是，报错：该周转标签不符合先进先出规则
        // 6、正反膜剩余数量：当前Pi正反膜标签周转数量-使用数量
//        List<TPiRecords> list = piService.list(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getOrderId, piRecords.getOrderId()).eq(TPiRecords::getMaterialCode, piRecords.getMaterialCode()).eq(TPiRecords::getPiType, piRecords.getPiType()).apply("(turnover_quantity - used_number > 0) and create_time >= DATE_SUB(NOW(), INTERVAL 48 HOUR) ").orderByAsc(TPiRecords::getId));
        Double quantity = piRecords.getTurnoverQuantity() - piRecords.getUsedNumber();
        Assert.isFalse(quantity <= 0, FilmApplicationResponseCode.TURNOVER_QUANTITY_IS_USED);
        //Assert.notEmpty(list, FilmApplicationResponseCode.LABEL_NOT_EXIST);
//        if (CollectionUtil.isNotEmpty(list)) {
//            Assert.isFalse(list.get(0).getCreateTime().getTime() != piRecords.getCreateTime().getTime(), FilmApplicationResponseCode.LABEL_ERROR_RULE);
//        }
        return Math.round(quantity);
    }

    @Override
    public boolean delete(String id) {
        return filmApplicationRepository.delete(id);
    }

    @Override
    public PageResult<FilmApplicationEntity> pageQuery(FilmApplicationQueryEntity filmApplicationQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(filmApplicationQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), filmApplicationQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                filmApplicationQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<FilmApplicationEntity> pageResult = filmApplicationRepository.pageQuery(filmApplicationQueryEntity, pageQuery);
        for (FilmApplicationEntity entity : pageResult.getData()) {
            if (!StringUtil.isNullOrEmpty(entity.getTurnoverLabel())) {
                entity.setBatchNumber(entity.getTurnoverLabel().split("/")[3]);
                String dateString = entity.getBatchNumber();
                SimpleDateFormat originalFormat = new SimpleDateFormat("yyyyMMdd");
                SimpleDateFormat targetFormat = new SimpleDateFormat("yyyy-MM-dd");
                try {
                    Date date = originalFormat.parse(dateString);
                    String formattedDate = targetFormat.format(date);
                    entity.setDatestr(formattedDate);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<FilmApplicationEntity> listQuery(FilmApplicationQueryEntity filmApplicationQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(filmApplicationQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), filmApplicationQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                filmApplicationQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<FilmApplicationEntity> pageResult = filmApplicationRepository.listQuery(filmApplicationQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }
}
