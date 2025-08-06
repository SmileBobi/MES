package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.PackageTransferCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.WmsResponseCode;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.PackageTransferService;
import cn.com.pinai.center.service.WmsService;
import cn.com.pinai.center.wms.WmsResult;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.api.resp.TokenOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.PACKAGE_TRANSFER)
public class PackageTransferServiceImpl implements PackageTransferService, BatchHandler<PackageTransferEntity> {

    @Resource
    private PackageTransferRepository packageTransferRepository;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Resource
    private PackageRecordsRepository packageRecordsRepository;

    @Resource
    private BoxNumberManagementRepository boxNumberManagementRepository;

    @Resource
    private ESReportRepository esReportRepository;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private UserFeign userFeign;

    @Resource
    private WmsService wmsService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(PackageTransferEntity packageTransferEntity) {
        this.checkTrunk(packageTransferEntity);
        this.beforeCheck(packageTransferEntity);
        String transferCode = idGenerator.generatorPackageTransfer();
        packageTransferEntity.setTransferCode(transferCode);
        packageTransferEntity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        if(packageTransferRepository.add(packageTransferEntity)){
            this.updateNewBoxNumberManagement(packageTransferEntity);
            this.updateOldBoxNumberManagement(packageTransferEntity);
        };
    }

    @Override
    public void edit(PackageTransferEntity packageTransferEntity) {
        this.beforeCheck(packageTransferEntity);
        packageTransferRepository.edit(packageTransferEntity);
    }

    @Override
    public void delete(String transferCode) {
        PackageTransferEntity transferEntity = packageTransferRepository.getEntityByTransferCode(transferCode);
        Assert.notNull(transferEntity, PackageTransferCode.TRANSFER_INFO_NOT_EXISTED, transferCode);
        /*Assert.isFalse(transferEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), PackageTransferCode.TRANSFER_START_SUCCEED, transferCode);*/
        packageTransferRepository.delete(transferCode);
    }

    @Override
    public PageResult<PackageTransferEntity> pageQuery(PackageTransferQueryEntity packageTransferQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(packageTransferQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), packageTransferQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                packageTransferQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }else{
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                packageTransferQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<PackageTransferEntity> pageResult = packageTransferRepository.pageQuery(packageTransferQueryEntity, pageQueryEntity);
        List<PackageTransferEntity> data = pageResult.getData();
        for (PackageTransferEntity entity : data) {
            String status = ReviewStatusEnum.getDescByStatus(entity.getStatus());
            entity.setStatusDesc(status);
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public PackageReportExpandEntity productionCodeQueryReportExpand(String productionCode) {
        MaterialProduceReportEntity reportEntity = materialProduceReportRepository.productionCodeQueryReport(productionCode);
        Assert.notNull(reportEntity, PackageTransferCode.REPORT_NOT_EXISTED, productionCode);
        //获取之前箱号信息
        PackageRecordsEntity oldPackage = packageRecordsRepository.getPackageCodeByEntity(reportEntity.getPackageCode());
        Assert.notNull(oldPackage, PackageTransferCode.PACKAGE_OLD_RECORDS_NOT_EXISTED, reportEntity.getPackageCode());
        PackageReportExpandEntity entity = new PackageReportExpandEntity();
        entity.setMaterialProductionCode(reportEntity.getMaterialProductionCode());
        entity.setMaterialCode(reportEntity.getMaterialCode());
        entity.setOrderId(reportEntity.getOrderId());
        entity.setPackageCode(reportEntity.getPackageCode());
        entity.setPackageCapacity(oldPackage.getPackageCapacity());
        entity.setAccomplishQuantity(oldPackage.getAccomplishQuantity());
        return entity;
    }

    @Override
    public PackageTransferEntity checkEntityExist(String identifyingId) {
        PackageTransferEntity entity = packageTransferRepository.getEntityByTransferCode(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL);
        return entity;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchReviewHandler(PackageTransferEntity packageTransferEntity, String identifyingId) {
        Assert.isFalse(packageTransferEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        //新箱号记录验证
        PackageRecordsEntity packageEntity = packageRecordsRepository.getPackageCodeByEntity(packageTransferEntity.getNewPackage());
        Assert.notNull(packageEntity, PackageTransferCode.PACKAGE_NEW_RECORDS_NOT_EXISTED, packageTransferEntity.getMaterialProductionCode());
        //完成数量
        Assert.isFalse(packageEntity.getPackageCapacity().equals(packageEntity.getAccomplishQuantity()), PackageTransferCode.PACKAGE_COMPLETED, packageEntity.getPackageCode(), packageEntity.getAccomplishQuantity());
        //旧箱号 -1 新箱号+1
        Assert.isTrue(packageRecordsRepository.reduceFinishNum(packageTransferEntity.getOldPackage(), 1), PackageTransferCode.OLD_PACKAGE_TRANSFER_ERROR);
        Assert.isTrue(packageRecordsRepository.increFinishNum(packageTransferEntity.getNewPackage(), 1), PackageTransferCode.NEW_PACKAGE_TRANSFER_ERROR);
        //修改报工箱号
        Assert.isTrue(materialProduceReportRepository.updatePackageReportPackageCode(packageTransferEntity.getMaterialProductionCode(), packageTransferEntity.getNewPackage(), packageTransferEntity.getOldPackage()), PackageTransferCode.TRANSFER_UPDATE_REPORT_CODE_ERROR, packageTransferEntity.getMaterialProductionCode());
        //更新转箱状态
        Assert.isTrue(packageTransferRepository.updateStatus(identifyingId, ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ERROR, identifyingId);
    }

    private void beforeCheck(PackageTransferEntity packageTransferEntity) {
        TokenOutInfo token = getToken();
        Assert.isFalse(ObjectUtil.isNull(token), WmsResponseCode.TOKEN_IS_NOT_EXIST);
        String tokenValue = token.getTokenValue();//获取mes token值
        //新箱号与原箱号中的日期不一致时，不可转移，弹框提示：请选择同日期的箱号进行转移
        String oldMaterialCode = packageTransferEntity.getOldMaterialCode();
        String newMaterialCode = packageTransferEntity.getNewMaterialCode();
        String newDate = packageTransferEntity.getNewPackage().substring(oldMaterialCode.length(),oldMaterialCode.length()+6);
        String oldDate = packageTransferEntity.getOldPackage().substring(newMaterialCode.length(),oldMaterialCode.length()+6);
        //根据箱号查询wms库存记录
        WmsResult<WmsPackageInventoryEntity> response = wmsService.getByPackageCode(tokenValue, packageTransferEntity.getOldPackage());
        WmsPackageInventoryEntity oldRecords = response.getData();
        response = wmsService.getByPackageCode(tokenValue, packageTransferEntity.getNewPackage());
        WmsPackageInventoryEntity newRecords = response.getData();
        Assert.isNull(oldRecords, WmsResponseCode.PACKAGE_IS_IN_WMS, packageTransferEntity.getOldPackage());
        Assert.isNull(newRecords, WmsResponseCode.PACKAGE_IS_IN_WMS, packageTransferEntity.getNewPackage());
        //        Assert.isTrue(newDate.equals(oldDate), PackageTransferCode.PACKAGE_DATE_ERROR);
        Assert.isTrue(packageTransferEntity.getNewMaterialCode().equals(packageTransferEntity.getOldMaterialCode()), PackageTransferCode.MATERIAL_CODE_DISAFFINITY, packageTransferEntity.getNewMaterialCode(), packageTransferEntity.getOldMaterialCode());
        Assert.isFalse(packageTransferEntity.getNewPackage().equals(packageTransferEntity.getOldPackage()), PackageTransferCode.PACKAGE_CODE_IDENTICAL, packageTransferEntity.getNewPackage(), packageTransferEntity.getOldPackage());
        //获取之前报工数据
        MaterialProduceReportEntity reportEntity = materialProduceReportRepository.productionCodeQueryReport(packageTransferEntity.getMaterialProductionCode());
        Assert.notNull(reportEntity, PackageTransferCode.REPORT_NOT_EXISTED, packageTransferEntity.getMaterialProductionCode());
        //获取之前箱号信息
        PackageRecordsEntity oldPackage = packageRecordsRepository.getPackageCodeByEntity(packageTransferEntity.getOldPackage());
        Assert.notNull(oldPackage, PackageTransferCode.PACKAGE_OLD_RECORDS_NOT_EXISTED, packageTransferEntity.getMaterialProductionCode());
        //获取新箱号信息
        PackageRecordsEntity newPackage = packageRecordsRepository.getPackageCodeByEntity(packageTransferEntity.getNewPackage());
        Assert.notNull(newPackage, PackageTransferCode.PACKAGE_NEW_RECORDS_NOT_EXISTED, packageTransferEntity.getMaterialProductionCode());
        //新箱号的是否完成
        Assert.isFalse(newPackage.getPackageCapacity().equals(newPackage.getAccomplishQuantity()), PackageTransferCode.PACKAGE_COMPLETED, newPackage.getPackageCode(), newPackage.getAccomplishQuantity());
        //旧箱号 -1 新箱号+1
        Assert.isTrue(packageRecordsRepository.reduceFinishNum(packageTransferEntity.getOldPackage(), 1), PackageTransferCode.OLD_PACKAGE_TRANSFER_ERROR);
        Assert.isTrue(packageRecordsRepository.increFinishNum(packageTransferEntity.getNewPackage(), 1), PackageTransferCode.NEW_PACKAGE_TRANSFER_ERROR);
        //修改报工箱号
        Assert.isTrue(materialProduceReportRepository.updatePackageReportPackageCode(packageTransferEntity.getMaterialProductionCode(), packageTransferEntity.getNewPackage(), packageTransferEntity.getOldPackage()), PackageTransferCode.TRANSFER_UPDATE_REPORT_CODE_ERROR, packageTransferEntity.getMaterialProductionCode());
        //修改无聊产品表对应箱号
        Assert.isTrue(materialProductRepository.updatePackageType(packageTransferEntity.getMaterialProductionCode(), packageTransferEntity.getNewPackage()), PackageTransferCode.TRANSFER_UPDATE_MATERIAL_PRODUCT_CODE_ERROR, packageTransferEntity.getMaterialProductionCode());
    }

    private void checkTrunk(PackageTransferEntity packageTransferEntity) {
            String packageCode = packageTransferEntity.getNewPackage();
            String materialProductionCode = packageTransferEntity.getMaterialProductionCode();
            // 查询该箱号已存放几个日期的产品
            BoxNumberManagementEntity entity = boxNumberManagementRepository.getOneByPackageCode(packageCode);
            if (ObjectUtil.isNotNull(entity) && !StringUtils.isNullOrEmpty(materialProductionCode)) {
                if (!StringUtils.isNullOrEmpty(entity.getDateAllowed())) {
                    List<String> dateList = Arrays.asList(entity.getDateAllowed().split(","));
                    List arrList = new ArrayList(dateList);
                    // 全局搜索：产品序列号规则改完需改这边
                    String compareDateStr;
                    if (materialProductionCode.contains("YK1")) {
                        compareDateStr = materialProductionCode.substring(0, 7);
                    } else if (materialProductionCode.contains("PYK") || materialProductionCode.contains("QYK") ||
                            materialProductionCode.contains("YNB")||materialProductionCode.contains("YFB")||
                            materialProductionCode.contains("YMB")||materialProductionCode.contains("YZB")) {
                        compareDateStr = materialProductionCode.substring(0, 12);
                    } else {
                        compareDateStr = materialProductionCode.substring(0, 9);
                    }

                    //校验该箱是否能存放多个日期
                    Assert.isFalse(arrList.size() == entity.getDaysAllowed()&& !arrList.contains(compareDateStr), ReportResponseCode.DAY_ALLOWED, entity.getDaysAllowed());

                }
            }

    }

    private void updateNewBoxNumberManagement(PackageTransferEntity packageTransferEntity) {
        // 全局搜索：产品序列号规则改完需改这边
        String dateStr = packageTransferEntity.getMaterialProductionCode();
        if (dateStr.contains("YK1")) {
            dateStr = dateStr.substring(0, 7);
        } else if (dateStr.contains("PYK") || dateStr.contains("QYK") ||
                dateStr.contains("YMB") || dateStr.contains("YZB") ||
                dateStr.contains("YFB") || dateStr.contains("YMB") ) {
            dateStr = dateStr.substring(0, 12);
        } else {
            dateStr = dateStr.substring(0, 9);
        }
        BoxNumberManagementEntity entity = boxNumberManagementRepository.getOneByPackageCode(packageTransferEntity.getNewPackage());
        if (ObjectUtil.isNotNull(entity)) {
            if (ObjectUtil.isNotNull(entity.getDateAllowed())) {
                List<String> dateList = Arrays.asList(entity.getDateAllowed().split(","));
                List arrList = new ArrayList(dateList);
                if (!arrList.contains(dateStr) && entity.getDaysAllowed() > arrList.size()) {
                    arrList.add(dateStr);
                    // 设置已经存放的产品日期
                    entity.setDateAllowed(String.join(",", arrList));
                    boxNumberManagementRepository.edit(entity);
                }
            } else {
                // 设置第一次报工的产品日期
                entity.setDateAllowed(dateStr);
                boxNumberManagementRepository.edit(entity);
            }
        }
    }

    private void updateOldBoxNumberManagement(PackageTransferEntity packageTransferEntity) {
        Boolean updateFlag = true;
        String dateStr = packageTransferEntity.getMaterialProductionCode();
        if (dateStr.contains("YK1")) {
            dateStr = dateStr.substring(0, 7);
        } else if (dateStr.contains("PYK") || dateStr.contains("QYK") ||
                dateStr.contains("AAYMB") || dateStr.contains("AAYZB") ||
                dateStr.contains("ABYMB") || dateStr.contains("ABYZB") ||
                dateStr.contains("ADYMB") || dateStr.contains("ADYZB") || dateStr.contains("ACYNB") ||
                dateStr.startsWith("AEYMB") || dateStr.startsWith("AEYZB")) {
            dateStr = dateStr.substring(0, 12);
        } else {
            dateStr = dateStr.substring(0, 9);
        }
        //获取原箱号
        String oldPackageCode = packageTransferEntity.getOldPackage();
        //根据箱号获取原箱中所有产品序列号
        List<String> materialProductionCodes = new ArrayList<>();
        List<MaterialProduceReportEntity> reportEntities = esReportRepository.queryListByPackageCode(oldPackageCode,Boolean.FALSE,Boolean.TRUE,Boolean.TRUE);
        for (MaterialProduceReportEntity reportEntity:reportEntities) {
            if(!packageTransferEntity.getMaterialProductionCode().equals(reportEntity.getMaterialProductionCode())) {
                materialProductionCodes.add(reportEntity.getMaterialProductionCode());
            }
        }
        //遍历产品序列号集合,校验箱中日期是否减少
        for (String materialProductionCode:materialProductionCodes) {
            String otherDateStr = getDateStr(materialProductionCode);
            if(dateStr.equals(otherDateStr)){
                updateFlag = false;
                break;
            }
        }
        //获取原箱号的箱号管理信息
        BoxNumberManagementEntity entity = boxNumberManagementRepository.getOneByPackageCode(packageTransferEntity.getNewPackage());
        if (ObjectUtil.isNotNull(entity)) {
            //获取已经报工的产品日期
            if (ObjectUtil.isNotNull(entity.getDateAllowed())) {
                List<String> dateList = Arrays.asList(entity.getDateAllowed().split(","));
                //箱中产品日期集合
                List arrList = new ArrayList(dateList);
                if (updateFlag) {
                    arrList.remove(dateStr);
                    // 更新已经存放的产品日期
                    entity.setBoxNumber(oldPackageCode);
                    entity.setDateAllowed(String.join(",", arrList));
                    boxNumberManagementRepository.edit(entity);
                }
            }
        }
    }

    private String getDateStr(String dateStr) {
        //序列号日期截取
        if (dateStr.contains("YK1")) {
            dateStr = dateStr.substring(0, 7);
        } else if (dateStr.contains("PYK") || dateStr.contains("QYK") ||
                dateStr.contains("AAYMB") || dateStr.contains("AAYZB") ||
                dateStr.contains("ABYMB") || dateStr.contains("ABYZB") ||
                dateStr.contains("ADYMB") || dateStr.contains("ADYZB") || dateStr.contains("ACYNB") ||
                dateStr.startsWith("AEYMB") || dateStr.startsWith("AEYZB")) {
            dateStr = dateStr.substring(0, 12);
        } else {
            dateStr = dateStr.substring(0, 9);
        }
        return  dateStr;
    }

    private TokenOutInfo getToken() {
        AuthUserReq param = new AuthUserReq();
        param.setIdentification("18888888888");
        param.setPassword("666666");
        param.setType("10");
        WmsResult token = wmsService.getToken(param);
        if (token != null) {
            return (TokenOutInfo) token.getData();
        } else {
            return null;
        }
    }

}