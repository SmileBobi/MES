package cn.com.pinai.center.ext.impl;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.cache.RedisCacheManager;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import org.apache.commons.collections4.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Extension(bizId = ReportTypeConstant.PACK)
public class PackageReportExtPnt extends AbstractReportExtPnt<PackageReportEntity> {

    @Resource
    private MaterialProductRepository materialProductRepository;
    @Resource
    private ProductionOrderRepository productionOrderRepository;
    @Resource
    private ProductProductionRecordsRepository recordsRepository;
    @Resource
    private RedisCacheManager redisCacheManager;
    @Resource
    private PackageRecordsRepository packageRecordsRepository;
    @Resource
    private BoxNumberManagementRepository boxNumberManagementRepository;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private MaterialPointRepository materialPointRepository;
    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private ReportLockRepository reportLockRepository;

    private static final String CHECK_MATERIAL_CODE = "KYCPWJ02330";

    @Override
    protected void checkPreviousProduce(PackageReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 执行过的工序列表
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        //当执行过的最后一道工序为FQC检验时，检验的时间
        /*if(oldReportList.size() > 2){
            MaterialProduceReportEntity lastData = oldReportList.get(oldReportList.size() - 1);
            if(lastData.getReportType().equals(ReportTypeEnum.APPEARANCE.getType()) ){
                //获取当前时间
                LocalDateTime now = LocalDateTime.now();
                LocalDateTime lastDateTime = DateHelper.asLocalDateTime(lastData.getOperationTime());
                Duration duration = Duration.between(lastDateTime,now);
               // Assert.isTrue(duration.toMillis() >= 300000,ReportResponseCode.FQC_REPORT_ERROR);
            }
        }*/
        //当前执行的工序
        ProcessEntity currentProcedure = reportEntity.getCurrentProcedure();
        //循环工序列表
        for (ProcessEntity processEntity : reportEntity.getWorkProcedureList()) {
            // 非扫码报工 跳出
            if (NonScanRepostEnum.NEED_NON_SCAN_REPORT.getCode().equals(processEntity.getWorkReportNonScan())) {
                return;
            }
            // 如果是当前工序，则跳出
            if (processEntity.getWorkProcessCode().equals(currentProcedure.getWorkProcessCode())) {
                return;
            }
            // 获取当前工序的报工列表
            List<MaterialProduceReportEntity> materialProduceReportEntities = oldReportList.stream()
                    .filter(oldProduce -> processEntity.getWorkProcessCode().equals(oldProduce.getProcedureCode()))
                    .collect(Collectors.toList());
            // 判断当前工序有没有执行
            Assert.notEmpty(materialProduceReportEntities, ReportResponseCode.PREVIOUS_STEP_NOT_EXECUTED,
                    processEntity.getWorkProcessName());

            if ("开裂检测".equals(processEntity.getWorkProcessName())) {
                // 开裂检测校验         初判：判断哪几个点是ng，哪几个点未做（目前点位只有123456六个点位） ;复判：只判断哪几个点是ng
                checkCrack(baseMaterialProduceReportEntity.getMaterialProductionCode());
            } else {
                // 判断当前工序有没有OK
                boolean previousProducePassed = OkNgEnum.OK.getCode().equals(materialProduceReportEntities.get(materialProduceReportEntities.size() - 1).getResult());
                Assert.isTrue(previousProducePassed, ReportResponseCode.PREVIOUS_STEP_NG,processEntity.getWorkProcessName());
            }
        }
    }

    @Override
    protected void otherCheck(PackageReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 如果当前产品关联的物料编码与上次包装报工不一致，则禁止报工
        String lastMaterialCode = baseMaterialProduceReportEntity.getMaterialCode();
        // 获取当前产品的物料编码
        String materialCode = reportEntity.getProductionOrder().getMaterialCode();
        Assert.isFalse(!lastMaterialCode.equals(materialCode),ReportResponseCode.PACKAGE_REPORT_MATERIAL_CHANGED,materialCode, lastMaterialCode);

        String materialProductionCode = baseMaterialProduceReportEntity.getMaterialProductionCode();
        //料号：2630 规则：序列号包含YK12184的报错提示：产品NG有双铜片风险，请挑出该物料
        if (materialCode.equals(CHECK_MATERIAL_CODE)) {
            Assert.isFalse(materialProductionCode.contains("YK12184"), ReportResponseCode.CHECK_MATERIAL_CODE_ERROR, materialCode, materialProductionCode);
        }
        // 电阻测试NG数量大于3      提示：该序列号电测NG数量大于3，不可报工！
        List<MaterialProduceReportEntity> resistanceRecord = materialProduceReportRepository.getAllResistanceRecordByProductionCode(materialProductionCode).stream().filter(x -> x.getResult().equals(OkNgEnum.NG.getCode())).collect(Collectors.toList());
        Assert.isFalse(resistanceRecord.size() > 3, ReportResponseCode.RESISTANCE_NG, baseMaterialProduceReportEntity.getMaterialProductionCode());

        // 尾箱校验
        checkTrunk(reportEntity, materialProductionCode);
        super.otherCheck(baseMaterialProduceReportEntity, reportEntity);
    }

    /**
     * 重新父类锁定逻辑
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    @Override
    public void checkLock(PackageReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<ReportLockEntity> reportLocks = reportLockRepository.getByMaterialCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        if(CollectionUtils.isNotEmpty(reportLocks)){
            throw new BusinessException(ReportResponseCode.REPORT_IS_LOCKED);
        }
        boolean currentProduceReported = reportEntity.getOldReportList().stream().anyMatch(item -> item.getReportLock().equals(ReportLockStateEnum.LOCKED.getState()));
        Assert.isFalse(currentProduceReported, ReportResponseCode.REPORT_IS_LOCKED);
    }

    private void checkCrack(String materialProductionCode) {
        // 开裂检测校验         初判：判断哪几个点是ng，哪几个点未做（目前点位只有123456六个点位） ;复判：只判断哪几个点是ng
        List<MaterialProduceReportEntity> crackRecord = materialProduceReportRepository.getAllCrackRecordByProductionCode(materialProductionCode);
        if (crackRecord.size() > 0) {
            MaterialProduceReportEntity crackLatestRecord = crackRecord.get(0);
            // 查询t_material_point记录------子表点位信息
            List<MaterialPointEntity> crackPointRecord = materialPointRepository.listByMaterialProductionCodeAndOperationType(crackLatestRecord.getMaterialProductionCode(), crackLatestRecord.getOperationType());
            if (crackPointRecord.size() > 0) {
                // 正常报工的数据
                // ng的数据
                List<MaterialPointEntity> ngCrackRecord = crackPointRecord.stream().filter(x -> x.getResult().equals(OkNgEnum.NG.getCode())).collect(Collectors.toList());
                // ng的点位
                StringBuffer ngPoint = new StringBuffer();
                if (ngCrackRecord.size() > 0) {
                    ngCrackRecord.forEach((x) -> {
                        ngPoint.append("点位" + x.getPointId() + "、");
                    });
                    // NG点位校验
                    Assert.isFalse(ngPoint.length() > 0, ReportResponseCode.CRACK_DETECTION_NG_POINT, ngPoint.substring(0, ngPoint.length() - 1));
                }


                if (CCDOperationTypeEnum.FIRST_JUDGMENT.getType().equals(crackLatestRecord.getOperationType())) {
                    // 未做的点位
                    StringBuffer todoPoint = new StringBuffer();
                    if (crackPointRecord.size() < crackPointRecord.get(0).getReportCount()) {

                        // 说明有未做的点位
                        // 已经报工的点位
                        List<String> crackPointList = crackPointRecord.stream().map(MaterialPointEntity::getPointId).collect(Collectors.toList());
                        // 根据报工总次数动态生成点位list
                        List<String> pointList = new ArrayList<>();
                        for (int i = 1; i <= crackPointRecord.get(0).getReportCount(); i++) {
                            pointList.add(String.valueOf(i));
                        }
                        // 获取未做的点位
                        for (String point : pointList) {
                            if (!crackPointList.contains(point)) {
                                todoPoint.append("点位" + point + "、");
                            }
                        }
                        if (todoPoint.length() > 0) {
                            // 未做点位校验
                            Assert.isFalse(todoPoint.length() > 0, ReportResponseCode.CRACK_DETECTION_TO_DO_POINT, todoPoint.substring(0, todoPoint.length() - 1));
                        }
                    }
                }
            } else {
                // 导入的数据
                Assert.isFalse(OkNgEnum.NG.getCode().equals(crackLatestRecord.getResult()), ReportResponseCode.CRACK_DETECTION_NG);
            }

        }
    }

    private void checkTrunk(ReportEntity reportEntity, String materialProductionCode) {
        // 判断本次箱号编码是否可以存放多个日期的产品,不能存放则提示
        if (ObjectUtil.isNotNull(reportEntity.getPackageRecordsEntity())
                && !StringUtils.isNullOrEmpty(reportEntity.getPackageRecordsEntity().getPackageCode())
                && reportEntity.getPackageRecordsEntity().getAccomplishQuantity() != 0) {
            String packageCode = reportEntity.getPackageRecordsEntity().getPackageCode();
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
                        Assert.isFalse(arrList.size() == entity.getDaysAllowed()&& !arrList.contains(compareDateStr), ReportResponseCode.DAY_ALLOWED, entity.getDaysAllowed());

                }
            }
        }
    }

    @Override
    public ReportEntity initData(PackageReportEntity baseMaterialProduceReportEntity) {
        ReportEntity reportEntity = super.initData(baseMaterialProduceReportEntity);
        //校验包装箱号是否存在
        if (StrUtil.isNotBlank(baseMaterialProduceReportEntity.getPackageCode())) {
            String packageCode = baseMaterialProduceReportEntity.getPackageCode();
            PackageRecordsEntity packageCodeByEntity = packageRecordsRepository.getPackageCodeByEntity(packageCode);
            Assert.notNull(packageCodeByEntity, ReportResponseCode.PACKAGE_RECORDS_IS_NULL, packageCode);

            //判断是否满箱
//            Assert.isFalse(packageCodeByEntity.getPackageCapacity() <= packageCodeByEntity.getAccomplishQuantity(), ReportResponseCode.PACKAGE_RECORDS_IS_FULL, packageCodeByEntity.getPackageCode());

            //数量不等于才保存箱号信息
            if (!packageCodeByEntity.getAccomplishQuantity().equals(packageCodeByEntity.getPackageCapacity())) {
                reportEntity.setPackageRecordsEntity(packageCodeByEntity);
            }
        }
        return reportEntity;
    }

    @Override
    protected void beforeReport(PackageReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.beforeReport(baseMaterialProduceReportEntity, reportEntity);
        //点击开始报工 满箱将箱号直接置空， 没有箱号 直接生成
        if (ObjectUtil.isNull(reportEntity.getPackageRecordsEntity())) {
            // 当物料锁定状态为已锁定时新生成的箱号均为已锁定状态
            MaterialEntity materialEntity = materialRepository.getByCode(baseMaterialProduceReportEntity.getMaterialCode());
            Assert.notNull(materialEntity, BasicDataResponseCode.MATERIAL_STATUS_FAIL, baseMaterialProduceReportEntity.getMaterialCode());
            reportEntity.setPackageRecordsEntity(this.generatorPackageRecords(reportEntity, baseMaterialProduceReportEntity, materialEntity.getIsLock()));
        } else {
            // 更新箱号管理信息
            updateBoxNumberManagement(baseMaterialProduceReportEntity);
            packageRecordsRepository.increFinishNum(reportEntity.getPackageRecordsEntity().getPackageCode(), 1);
            reportEntity.getPackageRecordsEntity().setAccomplishQuantity(reportEntity.getPackageRecordsEntity().getAccomplishQuantity() + 1);
        }
    }

    private void updateBoxNumberManagement(PackageReportEntity baseMaterialProduceReportEntity) {
        // 全局搜索：产品序列号规则改完需改这边
        String dateStr = baseMaterialProduceReportEntity.getMaterialProductionCode();
        if (dateStr.contains("YK1")) {
            dateStr = dateStr.substring(0, 7);
        } else if (dateStr.contains("PYK") || dateStr.contains("QYK") ||
                dateStr.contains("YMB") || dateStr.contains("YZB") ||
                dateStr.contains("YNB") || dateStr.contains("YFB")) {
            dateStr = dateStr.substring(0, 12);
        } else {
            dateStr = dateStr.substring(0, 9);
        }
        BoxNumberManagementEntity entity = boxNumberManagementRepository.getOneByPackageCode(baseMaterialProduceReportEntity.getPackageCode());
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

    @Override
    protected void reportOk(PackageReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.reportOk(baseMaterialProduceReportEntity, reportEntity);
        // 修改包装箱类型
        materialProductRepository.updatePackageType(baseMaterialProduceReportEntity.getMaterialProductionCode(), reportEntity.getPackageRecordsEntity().getPackageCode());
        // 工单完成数量+1
        ProductionOrderEntity productionOrder = reportEntity.getProductionOrder();
        productionOrder.setAccomplishQuantity(productionOrder.getAccomplishQuantity() + 1);
        productionOrderRepository.increFinishNum(productionOrder.getOrderId(), 1);
        //新增生产产品记录
        MaterialProductEntity materialProduct = materialProductRepository.getOne(baseMaterialProduceReportEntity.getMaterialProductionCode());
        ProductProductionRecordsEntity productionRecords = recordsRepository.getOne(materialProduct.getMaterialProductCode());
        Assert.isNull(productionRecords, ReportResponseCode.PRODUCT_PRODUCTION_RECORDS_ENTITY_EXIST, materialProduct.getMaterialProductCode());
        ProductProductionRecordsEntity recordsEntity = new ProductProductionRecordsEntity();
        recordsEntity.setMaterialProductCode(materialProduct.getMaterialProductCode());
        recordsEntity.setMaterialCode(materialProduct.getMaterialCode());
        recordsEntity.setOrderId(materialProduct.getOrderId());
        recordsEntity.setMachineTypeId(reportEntity.getProductionOrder().getMachineTypeId());
        recordsEntity.setMachineTypeName(reportEntity.getProductionOrder().getMachineTypeName());
        recordsEntity.setStartTime(materialProduct.getCreateTime());
        recordsEntity.setEndTime(baseMaterialProduceReportEntity.getOperationTime());
        recordsRepository.add(recordsEntity);
        //统计当前订单报工完成的数量
        String statKey = CacheKeyPrefixEnum.ORDER_LATEST_STAT.getPrefix() + productionOrder.getMachineTypeId();
        PackageOrderLatestStatEntity statEntity = PackageOrderLatestStatEntity.builder().plannedQuantity(productionOrder.getPlannedQuantity()).orderId(productionOrder.getOrderId()).materialCode(materialProduct.getMaterialCode()).accomplishQuantity(productionOrder.getAccomplishQuantity() + 1).build();
        redisCacheManager.set(statKey, statEntity);
    }

    private PackageRecordsEntity generatorPackageRecords(ReportEntity reportEntity, PackageReportEntity packageReportEntity, String isLock) {
        //包装容量 包装料号
        PackageRecordsEntity recordsEntity = new PackageRecordsEntity(packageReportEntity.getPackageCapacity(), packageReportEntity.getMaterialCode());
        // 包装箱号编码现规则：物料编码+日期+流水码（流水码根据日期重置，根据料号重置）
//        Date date = new Date();
//        try {
//            // 日期改为箱内第一个产品的产品日期
//            date = customMaterialComparisonService.getDateByProductionCode(packageReportEntity.getMaterialProductionCode(), packageReportEntity.getMaterialCode());
//        } catch (ParseException e) {
//            throw new RuntimeException(e);
//        }
//        return packageRecordsRepository.addByMaterialCode(packageReportEntity.getMaterialProductionCode(), packageReportEntity.getMaterialCode(), recordsEntity, date, Boolean.FALSE);
        return packageRecordsRepository.addByMaterialCode(packageReportEntity.getMaterialProductionCode(), packageReportEntity.getMaterialCode(), recordsEntity, new Date(), Boolean.TRUE, isLock);
    }

    @Override
    protected void afterCancelReport(CancelReportEntity cancelReportEntity) {
        super.afterCancelReport(cancelReportEntity);
        // 包装类型
        materialProductRepository.updatePackageType(cancelReportEntity.getReportInfo().getMaterialProductionCode(), StrUtil.EMPTY);
        // 工单完成数量-1
        productionOrderRepository.decreFinishNum(cancelReportEntity.getReportInfo().getOrderId(), 1);
        // 查询生产产品记录表，并删除
        recordsRepository.delete(cancelReportEntity.getReportInfo().getMaterialProductionCode());
        //旧数据没有箱号 包装记录完成数量 -1
        MaterialProduceReportEntity reportInfo = cancelReportEntity.getReportInfo();
        if (StrUtil.isNotBlank(reportInfo.getExtraInfo())) {
            packageRecordsRepository.reduceFinishNum(reportInfo.getExtraInfo(), 1);
        }
    }
}
