package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.MaterialBatchDeductType;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.enums.MaterialBatchNumEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.MaterialBatchService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 焊接报告分机
 *
 * @author pinai
 * @date 2022/01/15
 */
@Extension(bizId = ReportTypeConstant.SOLDERING)
public class WeldReportExtPnt extends AbstractReportExtPnt<ProductWeldReportEntity> {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Resource
    private ProductionOrderDetailRepository productionOrderDetailRepository;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private ProductionOrderRepository productionOrderRepository;

    @Resource
    private GaugeRepository gaugeRepository;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Resource
    private MaterialBatchService materialBatchService;

    @Resource
    private TcoFeedingRepository tcoFeedingRepository;

    @Resource
    private MaterialBillRepository materialBillRepository;

    @Resource
    private TcoFeedingPrintRecordRepository tcoFeedingPrintRecordRepository;

    @Resource
    private MaterialModelComparisonRepository materialModelComparisonRepository;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private CertificateRepository certificateRepository;

    @Resource
    private AppearanceCheckRepository appearanceCheckRepository;

    @Resource
    private CuLabelRepository cuLabelRepository;

    @Override
    protected void report(ProductWeldReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.report(baseMaterialProduceReportEntity, reportEntity);
        MaterialProductEntity productEntity = materialProduceReportConverter.weldReportReqToMaterialProductEntity(baseMaterialProduceReportEntity);
        materialProductRepository.add(productEntity);
    }

    @Override
    protected void checkRepeatReport(ProductWeldReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.checkRepeatReport(baseMaterialProduceReportEntity, reportEntity);
        MaterialProductEntity entity = materialProductRepository.getOne(baseMaterialProduceReportEntity.getMaterialProductionCode());
        Assert.isNull(entity, ReportResponseCode.DEFAULT_REPORT_REPEAT);
    }

    @Override
    protected void otherCheck(ProductWeldReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.otherCheck(baseMaterialProduceReportEntity, reportEntity);
        //物料证书限制审核
        MaterialEntity materialEntity = materialRepository.getByCode(baseMaterialProduceReportEntity.getMaterialCode());
        if("1".equals(materialEntity.getIsLimit())){
            CertificateEntity certificateEntity = certificateRepository.getByCode(baseMaterialProduceReportEntity.getMaterialCode());
            Assert.notNull(certificateEntity, ReportResponseCode.CERTIFICATE_IS_NULL, baseMaterialProduceReportEntity.getMaterialCode());
            Assert.isTrue(certificateEntity.getBillState() == 1, ReportResponseCode.CERTIFICATE_NO_CHECK, baseMaterialProduceReportEntity.getMaterialCode());
        }

        String gaugeCode = baseMaterialProduceReportEntity.getAbrasivesCode();
        GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(gaugeEntity, ReportResponseCode.GAUGE_IS_NULL, gaugeCode);
        // 除正常状态外，焊接报工处均需提示报错：该治具状态为【目前状态】，不可使用
        Assert.isFalse(!gaugeEntity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()), ReportResponseCode.GAUGE_STATUS_IS_NOT_SUCCESS, UpkeepEnum.getDescByStatus(gaugeEntity.getGaugeStatus()));
        //检验订单已完成数量
        String workProcessCode = reportEntity.getCurrentProcedure().getWorkProcessCode();
        ProductionOrderDetailEntity detail = productionOrderDetailRepository.getProcessOkNumber(baseMaterialProduceReportEntity.getOrderId(), workProcessCode);
        Assert.notNull(detail, ReportResponseCode.PROCESS_OK_NUMBER_IS_NULL, baseMaterialProduceReportEntity.getOrderId(), workProcessCode);
        ProductionOrderEntity productionOrder = reportEntity.getProductionOrder();
        Assert.isFalse(productionOrder.getPlannedQuantity() <= detail.getOkQuantity(),ReportResponseCode.ORDER_QUANTITY_COMPLETED, productionOrder.getOrderId(), detail.getPlannedQuantity());

        //检验治具周期
        if (ObjectUtil.isNotEmpty(gaugeEntity.getMaintainCycle()) && ObjectUtil.isNotNull(gaugeEntity.getMaintainCycle())) {
            Assert.isTrue(gaugeEntity.getStatus() == 1, ReportResponseCode.GAUGE_NO_CHECK, gaugeCode);
            Assert.isTrue(gaugeEntity.getGaugeStatus() != 2, ReportResponseCode.GAUGE_IS_MAINTAIN, gaugeCode);
            Assert.isTrue(gaugeEntity.getGaugeStatus() != 3, ReportResponseCode.GAUGE_IS_DISABLE, gaugeCode);
            if (gaugeEntity.getGaugeStatus() == 1) {
                if (gaugeEntity.getMaintainCycle() > 0) {
                    if (gaugeEntity.getEstimateMaintainCount() <= gaugeEntity.getUseCount()) {
                        //更新治具状态
                        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.DISABLE.getStatus());
                        Assert.isFalse(gaugeEntity.getEstimateMaintainCount() <= gaugeEntity.getUseCount(),
                                ReportResponseCode.GAUGE_NEED_MAINTAIN, gaugeCode);
                    }
                }
            }
        }

        //检验治具上限
        GaugeCacheEntity gaugeCacheEntity = reportMsgCacheService.getGaugeCache(gaugeCode);
        if (ObjectUtil.isNotEmpty(gaugeCacheEntity) && ObjectUtil.isNotNull(gaugeCacheEntity)) {
            List<String> productionCodes = gaugeCacheEntity.getProductionCodes();

            //超过上限
            Assert.isFalse(productionCodes.size() >= gaugeCacheEntity.getUpperLimit(),
                    ReportResponseCode.GAUGE_EXCEED_UPPER_LIMIT, gaugeCode);
        }

        if (ObjectUtil.isNull(baseMaterialProduceReportEntity.getIsTcoLotCheck())){
            //关闭tcoLot校验
            baseMaterialProduceReportEntity.setIsTcoLotCheck(false);
        }

        //TCO LOT校验
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getTcoLot())
                && baseMaterialProduceReportEntity.getIsTcoLotCheck()) {
            TcoLotEntity tcoLotEntity = JSON.parseObject(baseMaterialProduceReportEntity.getTcoLot(), TcoLotEntity.class);
            //物料产品批次
            MaterialBatchCacheOutput materialBatchOutput = materialBatchService.getByMaterialCode(baseMaterialProduceReportEntity.getEquipmentId(), baseMaterialProduceReportEntity.getMaterialCode());

            //投料扣除
            String tcoLot1 = tcoLotEntity.getTcoLot1();
            String tcoLot2 = null;
            String tcoLot3 = null;
            String tcoLot4 = null;
            String oldTcoLot1 = null;
            String oldTcoLot2 = null;
            String oldTcoLot3 = null;
            String oldTcoLot4 = null;
            //产线id
            String productionLineId = reportEntity.getEquipmentInfo().getProductionLineId();
            if (MaterialBatchDeductType.RELEASE.equals(materialBatchOutput.getDeductType())) {
                //批次数1
                checkReleaseTcoLot(1, tcoLot1, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                //批次数2
                if (MaterialBatchNumEnum.BATCH_2.getCode().equals(materialBatchOutput.getBatchNum())) {
                    tcoLot2 = tcoLotEntity.getTcoLot2();
                    checkReleaseTcoLot(2, tcoLot2, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                }

                //批次数3
                if (MaterialBatchNumEnum.BATCH_3.getCode().equals(materialBatchOutput.getBatchNum())) {
                    tcoLot2 = tcoLotEntity.getTcoLot2();
                    checkReleaseTcoLot(2, tcoLot2, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                    tcoLot3 = tcoLotEntity.getTcoLot3();
                    checkReleaseTcoLot(3, tcoLot3, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                }
                //批次数4
                if (MaterialBatchNumEnum.BATCH_4.getCode().equals(materialBatchOutput.getBatchNum())) {
                    tcoLot2 = tcoLotEntity.getTcoLot2();
                    checkReleaseTcoLot(2, tcoLot2, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                    tcoLot3 = tcoLotEntity.getTcoLot3();
                    checkReleaseTcoLot(3, tcoLot3, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                    tcoLot4 = tcoLotEntity.getTcoLot4();
                    checkReleaseTcoLot(4, tcoLot4, materialBatchOutput, baseMaterialProduceReportEntity, productionLineId);
                }
            } else if (MaterialBatchDeductType.RELEASELABEL.equals(materialBatchOutput.getDeductType())) {//投料标签扣除
                //批次数1
                checkReleaseLabelTcoLot(1, tcoLot1, materialBatchOutput, baseMaterialProduceReportEntity);
                //批次数2
                if (MaterialBatchNumEnum.BATCH_2.getCode().equals(materialBatchOutput.getBatchNum())) {
                    tcoLot2 = tcoLotEntity.getTcoLot2();
                    checkReleaseLabelTcoLot(2, tcoLot2, materialBatchOutput, baseMaterialProduceReportEntity);
                }

                //批次数3
                if (MaterialBatchNumEnum.BATCH_3.getCode().equals(materialBatchOutput.getBatchNum())) {
                    tcoLot2 = tcoLotEntity.getTcoLot2();
                    checkReleaseLabelTcoLot(2, tcoLot2, materialBatchOutput, baseMaterialProduceReportEntity);
                    tcoLot3 = tcoLotEntity.getTcoLot3();
                    checkReleaseLabelTcoLot(3, tcoLot3, materialBatchOutput, baseMaterialProduceReportEntity);
                }

                //批次数4
                if (MaterialBatchNumEnum.BATCH_4.getCode().equals(materialBatchOutput.getBatchNum())) {
                    tcoLot2 = tcoLotEntity.getTcoLot2();
                    checkReleaseLabelTcoLot(2, tcoLot2, materialBatchOutput, baseMaterialProduceReportEntity);
                    tcoLot3 = tcoLotEntity.getTcoLot3();
                    checkReleaseLabelTcoLot(3, tcoLot3, materialBatchOutput, baseMaterialProduceReportEntity);
                    tcoLot4 = tcoLotEntity.getTcoLot4();
                    checkReleaseLabelTcoLot(4, tcoLot4, materialBatchOutput, baseMaterialProduceReportEntity);
                }
            }
        }

        //cu标签校验
        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu1())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu1(),baseMaterialProduceReportEntity.getMaterialCode(),1);
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu2())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu2(),baseMaterialProduceReportEntity.getMaterialCode(),2);
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu3())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu3(),baseMaterialProduceReportEntity.getMaterialCode(),3);
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu4())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu4(),baseMaterialProduceReportEntity.getMaterialCode(),4);
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu5())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu5(),baseMaterialProduceReportEntity.getMaterialCode(),5);
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu6())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu6(),baseMaterialProduceReportEntity.getMaterialCode(),6);
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu7())){
            checkCuLabel(baseMaterialProduceReportEntity.getCu7(),baseMaterialProduceReportEntity.getMaterialCode(),7);
        }
    }

    private void checkCuLabel(String cuLabel,String materialCode,Integer cuNum){
        AppearanceCheckEntity appearanceCheckEntity = appearanceCheckRepository.getByTurnoverLabel(cuLabel,cuNum);
        Assert.isFalse(ObjectUtil.isNull(appearanceCheckEntity), ReportResponseCode.CU_IS_NULL, cuLabel);
        Assert.isTrue(appearanceCheckEntity.getMaterialCode().equals(materialCode), ReportResponseCode.CU_MATERIAL_CODE_NO_EQUALLY);
        Assert.isTrue(appearanceCheckEntity.getTurnoverNum() - appearanceCheckEntity.getUseNum() > 0, ReportResponseCode.CU_NUM_ERROR);
    }

    /**
     * 投料批次数校验
     *
     * @param tcoLot
     */
    private String checkReleaseTcoLot(Integer type, String tcoLot, MaterialBatchCacheOutput materialBatchOutput, ProductWeldReportEntity baseMaterialProduceReportEntity, String productionLineId) {
        TcoFeedingEntity tcoFeedingEntity = tcoFeedingRepository.getEntity(tcoLot, baseMaterialProduceReportEntity.getMaterialCode(), productionLineId);
        Assert.isFalse(ObjectUtil.isNull(tcoFeedingEntity), ReportResponseCode.DC_FEEDING_IS_NULL, tcoLot);
        Assert.isTrue(tcoFeedingEntity.getFinishedProductMaterialCode().equals(baseMaterialProduceReportEntity.getMaterialCode()),
                ReportResponseCode.DC_FEEDING_IS_NULL, tcoLot);

        //型号校验
        MaterialModelComparisonEntity materialModelComparisonEntity = materialModelComparisonRepository.getByCode(tcoFeedingEntity.getFinishedProductMaterialCode());
        Assert.isFalse(ObjectUtil.isNull(materialModelComparisonEntity), ReportResponseCode.MATERIAL_MODEL_IS_NULL, tcoLot);
        Assert.isTrue(tcoFeedingEntity.getModel().equals(materialModelComparisonEntity.getModel()),
                ReportResponseCode.MODEL_IS_NULL, tcoLot);

        //物料清单
        MaterialBillEntity materialBillEntity = materialBillRepository.getByCode(tcoFeedingEntity.getFinishedProductMaterialCode(), tcoFeedingEntity.getShipmentItemNo());
        Assert.isFalse(ObjectUtil.isNull(materialBillEntity), ReportResponseCode.DC_MATERIAL_BILL_IS_NULL, tcoLot);

        MaterialBatchCacheOutput tcoLotCache = reportMsgCacheService.getTcoLotCache(baseMaterialProduceReportEntity.getEquipmentId(), baseMaterialProduceReportEntity.getMaterialCode());
        String oldBatchValue = null;
        switch (type) {
            case 1:
                oldBatchValue = tcoLotCache.getOldBatch1Value();
                break;
            case 2:
                oldBatchValue = tcoLotCache.getOldBatch2Value();
                break;
            case 3:
                oldBatchValue = tcoLotCache.getOldBatch3Value();
                break;
            case 4:
                oldBatchValue = tcoLotCache.getOldBatch4Value();
                break;
            default:
                break;
        }   
        //校验领料数
        if (StringUtils.isNullOrEmpty(oldBatchValue)) {
            Assert.isFalse(tcoFeedingEntity.getCount() < (tcoFeedingEntity.getDeductionOfRemainingQuantity() + materialBillEntity.getDosage().intValue()),
                    CommonResponseCode.TCO_LOT_ERROR, tcoLot);
        } else {
            TcoFeedingEntity oldTcoFeedingEntity = tcoFeedingRepository.getEntity(oldBatchValue, baseMaterialProduceReportEntity.getMaterialCode(), productionLineId);
            Assert.isFalse(tcoFeedingEntity.getCount() < (tcoFeedingEntity.getDeductionOfRemainingQuantity() + materialBillEntity.getDosage().intValue() - (oldTcoFeedingEntity.getCount() - oldTcoFeedingEntity.getDeductionOfRemainingQuantity())),
                    CommonResponseCode.TCO_LOT_ERROR, tcoLot);

        }
        return oldBatchValue;
    }

    /**
     * 投料标签打印批次数校验
     *
     * @param tcoLot
     */
    private String checkReleaseLabelTcoLot(Integer type, String tcoLot, MaterialBatchCacheOutput materialBatchOutput, ProductWeldReportEntity baseMaterialProduceReportEntity) {
        TcoFeedingPrintRecordEntity tcoFeedingPrintRecord = tcoFeedingPrintRecordRepository.getByQrCode(tcoLot);
        Assert.isFalse(ObjectUtil.isNull(tcoFeedingPrintRecord), ReportResponseCode.DC_FEEDING_RECORD_IS_NULL, tcoLot);
        Assert.isTrue(tcoFeedingPrintRecord.getFinishedProductMaterialCode().equals(baseMaterialProduceReportEntity.getMaterialCode()),
                ReportResponseCode.DC_FEEDING_RECORD_IS_NULL, tcoLot);

        //型号校验
        TcoFeedingEntity tcoFeedingEntity = tcoFeedingRepository.getOneById(tcoFeedingPrintRecord.getFeedingId());
        Assert.isFalse(ObjectUtil.isNull(tcoFeedingEntity), ReportResponseCode.DC_FEEDING_IS_NULL, tcoLot);
        MaterialModelComparisonEntity materialModelComparisonEntity = materialModelComparisonRepository.getByCode(tcoFeedingEntity.getFinishedProductMaterialCode());
        Assert.isFalse(ObjectUtil.isNull(materialModelComparisonEntity), ReportResponseCode.MATERIAL_MODEL_IS_NULL, tcoLot);
        Assert.isTrue(tcoFeedingEntity.getModel().equals(materialModelComparisonEntity.getModel()),
                ReportResponseCode.MODEL_IS_NULL, tcoLot);

        //物料清单
        MaterialBillEntity materialBillEntity = materialBillRepository.getByCode(tcoFeedingPrintRecord.getFinishedProductMaterialCode(), tcoFeedingPrintRecord.getShipmentItemNo());
        Assert.isFalse(ObjectUtil.isNull(materialBillEntity), ReportResponseCode.DC_MATERIAL_BILL_IS_NULL, tcoLot);

        MaterialBatchCacheOutput tcoLotCache = reportMsgCacheService.getTcoLotCache(baseMaterialProduceReportEntity.getEquipmentId(), baseMaterialProduceReportEntity.getMaterialCode());
        String oldBatchValue = null;
        switch (type) {
            case 1:
                oldBatchValue = tcoLotCache.getOldBatch1Value();
                break;
            case 2:
                oldBatchValue = tcoLotCache.getOldBatch2Value();
                break;
            case 3:
                oldBatchValue = tcoLotCache.getOldBatch3Value();
                break;
            case 4:
                oldBatchValue = tcoLotCache.getOldBatch4Value();
                break;
            default:
                break;
        }
        Assert.isFalse(tcoFeedingPrintRecord.getResidueCount() <= 0,
                CommonResponseCode.TCO_LOT_ERROR, tcoLot);
        //校验领料数
        if (StringUtils.isNullOrEmpty(oldBatchValue)) {
            Assert.isFalse(tcoFeedingPrintRecord.getResidueCount() < materialBillEntity.getDosage().intValue(),
                    CommonResponseCode.TCO_LOT_ERROR, tcoLot);
        } else {

            TcoFeedingPrintRecordEntity oldTcoFeedingEntity = tcoFeedingPrintRecordRepository.getByQrCode(oldBatchValue);
            Assert.isFalse(tcoFeedingPrintRecord.getResidueCount() < (materialBillEntity.getDosage().intValue() - oldTcoFeedingEntity.getResidueCount()),
                    CommonResponseCode.TCO_LOT_ERROR, tcoLot);
        }
        return oldBatchValue;
    }

    @Override
    protected void beforeReport(ProductWeldReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //修改外形校验周转标签数量
        CuLabelEntity cuLabelEntity = new CuLabelEntity();

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu1())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu1(),1);
            cuLabelEntity.setCu1(baseMaterialProduceReportEntity.getCu1());
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu2())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu2(),2);
            cuLabelEntity.setCu2(baseMaterialProduceReportEntity.getCu2());
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu3())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu3(),3);
            cuLabelEntity.setCu3(baseMaterialProduceReportEntity.getCu3());
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu4())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu4(),4);
            cuLabelEntity.setCu4(baseMaterialProduceReportEntity.getCu4());
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu5())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu5(),5);
            cuLabelEntity.setCu5(baseMaterialProduceReportEntity.getCu5());
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu6())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu6(),6);
            cuLabelEntity.setCu6(baseMaterialProduceReportEntity.getCu6());
        }

        if(!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCu7())){
            appearanceCheckRepository.updateUseNum(baseMaterialProduceReportEntity.getCu7(),7);
            cuLabelEntity.setCu7(baseMaterialProduceReportEntity.getCu7());
        }

        //添加cu标签
        if(!StringUtils.isNullOrEmpty(cuLabelEntity.getCu1()) ||
                !StringUtils.isNullOrEmpty(cuLabelEntity.getCu2()) ||
                !StringUtils.isNullOrEmpty(cuLabelEntity.getCu3()) ||
                !StringUtils.isNullOrEmpty(cuLabelEntity.getCu4()) ||
                !StringUtils.isNullOrEmpty(cuLabelEntity.getCu5()) ||
                !StringUtils.isNullOrEmpty(cuLabelEntity.getCu6()) ||
                !StringUtils.isNullOrEmpty(cuLabelEntity.getCu7())){
            cuLabelEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            cuLabelRepository.add(cuLabelEntity);
        }
    }


    @Override
    protected void reportOk(ProductWeldReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.reportOk(baseMaterialProduceReportEntity, reportEntity);
        materialProduceReportRepository.updateWeldMouldInfo(reportEntity.getCurrentReport().getReportId(), reportEntity.getCurrentReport().getMaterialProductionCode(), baseMaterialProduceReportEntity.getAbrasivesCode());

        //根据治具编号计数并放入缓存
        String gaugeCode = baseMaterialProduceReportEntity.getAbrasivesCode();
        GaugeCacheEntity gaugeCacheEntity = reportMsgCacheService.getGaugeCache(gaugeCode);
        if (ObjectUtil.isNotNull(gaugeCacheEntity)) {
            List<String> productionCodes = gaugeCacheEntity.getProductionCodes();

            productionCodes.add(baseMaterialProduceReportEntity.getMaterialProductionCode());
            reportMsgCacheService.setGaugeCache(gaugeCode, gaugeCacheEntity);
            reportEntity.setVoiceNumber(productionCodes.size());
        } else {
            GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
            Assert.notNull(gaugeEntity, ReportResponseCode.GAUGE_IS_NULL, gaugeCode);

            List<String> productionCodes = new ArrayList<>();
            productionCodes.add(baseMaterialProduceReportEntity.getMaterialProductionCode());
            gaugeCacheEntity = new GaugeCacheEntity();
            gaugeCacheEntity.setGaugeCode(gaugeCode);
            gaugeCacheEntity.setGaugeName(gaugeEntity.getGaugeName());
            gaugeCacheEntity.setUpperLimit(gaugeEntity.getSerialNumberUpperLimit());
            gaugeCacheEntity.setProductionCodes(productionCodes);
            gaugeCacheEntity.setOrderId(baseMaterialProduceReportEntity.getOrderId());
            gaugeCacheEntity.setMaterialCode(baseMaterialProduceReportEntity.getMaterialCode());

            reportMsgCacheService.setGaugeCache(gaugeCode, gaugeCacheEntity);
            reportMsgCacheService.expireGaugeCache(gaugeCode, 864000L);
            reportEntity.setVoiceNumber(1);
        }

        //TCO LOT校验
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getTcoLot())
                && baseMaterialProduceReportEntity.getIsTcoLotCheck()) {
            TcoLotEntity tcoLotEntity = JSON.parseObject(baseMaterialProduceReportEntity.getTcoLot(), TcoLotEntity.class);
            //物料产品批次
            MaterialBatchCacheOutput tcoLotCache = reportMsgCacheService.getTcoLotCache(baseMaterialProduceReportEntity.getEquipmentId(), baseMaterialProduceReportEntity.getMaterialCode());

            //投料扣除
            String tcoLot1 = tcoLotEntity.getTcoLot1();
            //产线id
            String productionLineId = reportEntity.getEquipmentInfo().getProductionLineId();
            if (MaterialBatchDeductType.RELEASE.equals(tcoLotCache.getDeductType())) {
                //批次数1
                tcoLotCache = increReleaseTcoLot(1, tcoLot1, tcoLotCache, productionLineId);
                //批次数2
                if (MaterialBatchNumEnum.BATCH_2.getCode().equals(tcoLotCache.getBatchNum())) {
                    String tcoLot2 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseTcoLot(2, tcoLot2, tcoLotCache, productionLineId);
                }

                //批次数3
                if (MaterialBatchNumEnum.BATCH_3.getCode().equals(tcoLotCache.getBatchNum())) {
                    String tcoLot2 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseTcoLot(2, tcoLot2, tcoLotCache, productionLineId);
                    String tcoLot3 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseTcoLot(3, tcoLot3, tcoLotCache, productionLineId);
                }

                //批次数4
                if (MaterialBatchNumEnum.BATCH_4.getCode().equals(tcoLotCache.getBatchNum())) {
                    String tcoLot2 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseTcoLot(2, tcoLot2, tcoLotCache, productionLineId);
                    String tcoLot3 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseTcoLot(3, tcoLot3, tcoLotCache, productionLineId);
                    String tcoLot4 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseTcoLot(4, tcoLot4, tcoLotCache, productionLineId);
                }
            } else if (MaterialBatchDeductType.RELEASELABEL.equals(tcoLotCache.getDeductType())) {//投料标签扣除
                //批次数1
                tcoLotCache = increReleaseLabelTcoLot(1, tcoLot1, tcoLotCache);

                //批次数2
                if (MaterialBatchNumEnum.BATCH_2.getCode().equals(tcoLotCache.getBatchNum())) {
                    String tcoLot2 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseLabelTcoLot(2, tcoLot2, tcoLotCache);
                }

                //批次数3
                if (MaterialBatchNumEnum.BATCH_3.getCode().equals(tcoLotCache.getBatchNum())) {
                    String tcoLot2 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseLabelTcoLot(2, tcoLot2, tcoLotCache);
                    String tcoLot3 = tcoLotEntity.getTcoLot3();
                    tcoLotCache = increReleaseLabelTcoLot(3, tcoLot3, tcoLotCache);
                }
                //批次数4
                if (MaterialBatchNumEnum.BATCH_4.getCode().equals(tcoLotCache.getBatchNum())) {
                    String tcoLot2 = tcoLotEntity.getTcoLot2();
                    tcoLotCache = increReleaseLabelTcoLot(2, tcoLot2, tcoLotCache);
                    String tcoLot3 = tcoLotEntity.getTcoLot3();
                    tcoLotCache = increReleaseLabelTcoLot(3, tcoLot3, tcoLotCache);
                    String tcoLot4 = tcoLotEntity.getTcoLot4();
                    tcoLotCache = increReleaseLabelTcoLot(4, tcoLot4, tcoLotCache);
                }
            }
            if (!StringUtils.isNullOrEmpty(tcoLotCache.getMontage1Use())) {
                tcoLotEntity.setTcoLot1(tcoLotCache.getMontage1Use());
            }
            if (!StringUtils.isNullOrEmpty(tcoLotCache.getMontage2Use())) {
                tcoLotEntity.setTcoLot2(tcoLotCache.getMontage2Use());
            }
            if (!StringUtils.isNullOrEmpty(tcoLotCache.getMontage3Use())) {
                tcoLotEntity.setTcoLot3(tcoLotCache.getMontage3Use());
            }
            if (!StringUtils.isNullOrEmpty(tcoLotCache.getMontage4Use())) {
                tcoLotEntity.setTcoLot3(tcoLotCache.getMontage4Use());
            }
            if (!StringUtils.isNullOrEmpty(tcoLotCache.getMontage1Use())
                    || !StringUtils.isNullOrEmpty(tcoLotCache.getMontage2Use())
                    || !StringUtils.isNullOrEmpty(tcoLotCache.getMontage3Use())
                    || !StringUtils.isNullOrEmpty(tcoLotCache.getMontage4Use())) {
                materialProduceReportRepository.updateWeldTcoLot(reportEntity.getCurrentReport().getReportId(), reportEntity.getCurrentReport().getMaterialProductionCode(), JSON.toJSONString(tcoLotEntity));
                tcoLotCache.setMontage1Use(null);
                tcoLotCache.setMontage2Use(null);
                tcoLotCache.setMontage3Use(null);
                tcoLotCache.setMontage4Use(null);
            }
            reportMsgCacheService.setTcoLotCache(baseMaterialProduceReportEntity.getEquipmentId(), baseMaterialProduceReportEntity.getMaterialCode(), tcoLotCache);
            reportMsgCacheService.expireTcoLotCache(baseMaterialProduceReportEntity.getEquipmentId(), baseMaterialProduceReportEntity.getMaterialCode(), 86400 * 30L);
        }

        //删除点位缓存
        reportMsgCacheService.delPointInfoCache(baseMaterialProduceReportEntity.getMaterialProductionCode());
    }

    private MaterialBatchCacheOutput increReleaseTcoLot(Integer type, String tcoLot, MaterialBatchCacheOutput tcoLotCache, String productionLineId) {
        TcoFeedingEntity tcoFeedingEntity = tcoFeedingRepository.getEntity(tcoLot, tcoLotCache.getCode(), productionLineId);

        //物料清单
        MaterialBillEntity materialBillEntity = materialBillRepository.getByCode(tcoFeedingEntity.getFinishedProductMaterialCode(), tcoFeedingEntity.getShipmentItemNo());
        String oldBatchValue = null;
        switch (type) {
            case 1:
                oldBatchValue = tcoLotCache.getOldBatch1Value();
                break;
            case 2:
                oldBatchValue = tcoLotCache.getOldBatch2Value();
                break;
            case 3:
                oldBatchValue = tcoLotCache.getOldBatch3Value();
                break;
            case 4:
                oldBatchValue = tcoLotCache.getOldBatch4Value();
                break;
            default:
                break;
        }

        //领料数
        if (StringUtils.isNullOrEmpty(oldBatchValue)) {
            tcoFeedingRepository.increUseNum(tcoFeedingEntity.getId(), materialBillEntity.getDosage().intValue());
        } else {
            TcoFeedingEntity oldTcoFeedingEntity = tcoFeedingRepository.getEntity(oldBatchValue, tcoLotCache.getCode(), productionLineId);
            Integer residueNum = oldTcoFeedingEntity.getCount() - oldTcoFeedingEntity.getDeductionOfRemainingQuantity();
            if (residueNum > 0 && residueNum < materialBillEntity.getDosage().intValue()) {
                tcoFeedingRepository.increUseNum(oldTcoFeedingEntity.getId(), residueNum);
                tcoFeedingRepository.increUseNum(tcoFeedingEntity.getId(), materialBillEntity.getDosage().intValue() - residueNum);
                tcoLot = oldBatchValue + "," + tcoLot;
                switch (type) {
                    case 1:
                        tcoLotCache.setOldBatch1Value(null);
                        tcoLotCache.setMontage1Use(tcoLot);
                        break;
                    case 2:
                        tcoLotCache.setOldBatch2Value(null);
                        tcoLotCache.setMontage2Use(tcoLot);
                        break;
                    case 3:
                        tcoLotCache.setOldBatch3Value(null);
                        tcoLotCache.setMontage3Use(tcoLot);
                        break;
                    case 4:
                        tcoLotCache.setOldBatch4Value(null);
                        tcoLotCache.setMontage4Use(tcoLot);
                        break;
                    default:
                        break;
                }
            } else if (residueNum > 0 && residueNum >= materialBillEntity.getDosage().intValue()) {
                tcoFeedingRepository.increUseNum(oldTcoFeedingEntity.getId(), materialBillEntity.getDosage().intValue());
                if (residueNum == materialBillEntity.getDosage().intValue()) {
                    switch (type) {
                        case 1:
                            tcoLotCache.setOldBatch1Value(null);
                            break;
                        case 2:
                            tcoLotCache.setOldBatch2Value(null);
                            break;
                        case 3:
                            tcoLotCache.setOldBatch3Value(null);
                            break;
                        case 4:
                            tcoLotCache.setOldBatch4Value(null);
                            break;
                        default:
                            break;
                    }
                }
            } else if (residueNum <= 0) {
                tcoFeedingRepository.increUseNum(tcoFeedingEntity.getId(), materialBillEntity.getDosage().intValue());
                switch (type) {
                    case 1:
                        tcoLotCache.setOldBatch1Value(null);
                        break;
                    case 2:
                        tcoLotCache.setOldBatch2Value(null);
                        break;
                    case 3:
                        tcoLotCache.setOldBatch3Value(null);
                        break;
                    case 4:
                        tcoLotCache.setOldBatch4Value(null);
                        break;
                    default:
                        break;
                }
            }
        }
        switch (type) {
            case 1:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch1Value())) {
                    tcoLotCache.setBatch1Value(tcoLot);
                }
                break;
            case 2:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch2Value())) {
                    tcoLotCache.setBatch2Value(tcoLot);
                }
                break;
            case 3:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch3Value())) {
                    tcoLotCache.setBatch3Value(tcoLot);
                }
            case 4:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch4Value())) {
                    tcoLotCache.setBatch4Value(tcoLot);
                }
                break;
            default:
                break;
        }
        return tcoLotCache;
    }

    private MaterialBatchCacheOutput increReleaseLabelTcoLot(Integer type, String tcoLot, MaterialBatchCacheOutput tcoLotCache) {
        TcoFeedingPrintRecordEntity tcoFeedingPrintRecord = tcoFeedingPrintRecordRepository.getByQrCode(tcoLot);

        //物料清单
        MaterialBillEntity materialBillEntity = materialBillRepository.getByCode(tcoFeedingPrintRecord.getFinishedProductMaterialCode(), tcoFeedingPrintRecord.getShipmentItemNo());
        String oldBatchValue = null;
        switch (type) {
            case 1:
                oldBatchValue = tcoLotCache.getOldBatch1Value();
                break;
            case 2:
                oldBatchValue = tcoLotCache.getOldBatch2Value();
                break;
            case 3:
                oldBatchValue = tcoLotCache.getOldBatch3Value();
                break;
            case 4:
                oldBatchValue = tcoLotCache.getOldBatch4Value();
                break;
            default:
                break;
        }

        //领料数
        if (StringUtils.isNullOrEmpty(oldBatchValue)) {
            tcoFeedingPrintRecordRepository.increUseNum(tcoFeedingPrintRecord.getId(), materialBillEntity.getDosage().intValue());
            tcoFeedingRepository.increUseNum(tcoFeedingPrintRecord.getFeedingId(), materialBillEntity.getDosage().intValue());
        } else {
            TcoFeedingPrintRecordEntity oldTcoFeedingEntity = tcoFeedingPrintRecordRepository.getByQrCode(oldBatchValue);
            //剩余数量
            Integer residueNum = oldTcoFeedingEntity.getResidueCount();
            if (residueNum > 0 && residueNum < materialBillEntity.getDosage().intValue()) {
                tcoFeedingPrintRecordRepository.increUseNum(oldTcoFeedingEntity.getId(), residueNum);
                tcoFeedingRepository.increUseNum(oldTcoFeedingEntity.getFeedingId(), residueNum);
                tcoFeedingPrintRecordRepository.increUseNum(tcoFeedingPrintRecord.getId(), materialBillEntity.getDosage().intValue() - residueNum);
                tcoFeedingRepository.increUseNum(tcoFeedingPrintRecord.getFeedingId(), materialBillEntity.getDosage().intValue() - residueNum);
                tcoLot = oldBatchValue + "," + tcoLot;
                switch (type) {
                    case 1:
                        tcoLotCache.setOldBatch1Value(null);
                        tcoLotCache.setMontage1Use(tcoLot);
                        break;
                    case 2:
                        tcoLotCache.setOldBatch2Value(null);
                        tcoLotCache.setMontage2Use(tcoLot);
                        break;
                    case 3:
                        tcoLotCache.setOldBatch3Value(null);
                        tcoLotCache.setMontage3Use(tcoLot);
                        break;
                    case 4:
                        tcoLotCache.setOldBatch4Value(null);
                        tcoLotCache.setMontage4Use(tcoLot);
                        break;
                    default:
                        tcoLot = oldBatchValue + "," + tcoLot;
                        break;
                }
            } else if (residueNum > 0 && residueNum >= materialBillEntity.getDosage().intValue()) {
                tcoFeedingPrintRecordRepository.increUseNum(oldTcoFeedingEntity.getId(), materialBillEntity.getDosage().intValue());
                tcoFeedingRepository.increUseNum(oldTcoFeedingEntity.getFeedingId(), materialBillEntity.getDosage().intValue());
                if (residueNum == materialBillEntity.getDosage().intValue()) {
                    switch (type) {
                        case 1:
                            tcoLotCache.setOldBatch1Value(null);
                            break;
                        case 2:
                            tcoLotCache.setOldBatch2Value(null);
                            break;
                        case 3:
                            tcoLotCache.setOldBatch3Value(null);
                            break;
                        case 4:
                            tcoLotCache.setOldBatch4Value(null);
                            break;
                        default:
                            break;
                    }
                }
            } else if (residueNum <= 0) {
                tcoFeedingPrintRecordRepository.increUseNum(tcoFeedingPrintRecord.getId(), materialBillEntity.getDosage().intValue());
                tcoFeedingRepository.increUseNum(tcoFeedingPrintRecord.getFeedingId(), materialBillEntity.getDosage().intValue());
                switch (type) {
                    case 1:
                        tcoLotCache.setOldBatch1Value(null);
                        break;
                    case 2:
                        tcoLotCache.setOldBatch2Value(null);
                        break;
                    case 3:
                        tcoLotCache.setOldBatch3Value(null);
                        break;
                    case 4:
                        tcoLotCache.setOldBatch4Value(null);
                        break;
                    default:
                        break;
                }
            }
        }

        switch (type) {
            case 1:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch1Value())) {
                    tcoLotCache.setBatch1Value(tcoLot);
                }
                break;
            case 2:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch2Value())) {
                    tcoLotCache.setBatch2Value(tcoLot);
                }
                break;
            case 3:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch3Value())) {
                    tcoLotCache.setBatch3Value(tcoLot);
                }
                break;
            case 4:
                if (StringUtils.isNullOrEmpty(tcoLotCache.getBatch4Value())) {
                    tcoLotCache.setBatch4Value(tcoLot);
                }
                break;
            default:
                break;
        }
        return tcoLotCache;
    }

    @Override
    protected ProductionOrderEntity getProductionOrder(ProductWeldReportEntity materialProductEntity) {
        return productionOrderRepository.getEntityByOrderId(materialProductEntity.getOrderId());
    }


    @Override
    protected void afterCancelReport(CancelReportEntity cancelReportEntity) {
        super.afterCancelReport(cancelReportEntity);
        materialProductRepository.delete(cancelReportEntity.getMaterialProduct().getMaterialProductCode());
    }
}
