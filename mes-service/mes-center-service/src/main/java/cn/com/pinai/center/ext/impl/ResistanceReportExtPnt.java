package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.ext.AbstractRepeatReportExtPnt;
import cn.com.pinai.center.repository.CodeRepaintRepository;
import cn.com.pinai.center.repository.CustomSwitchRepository;
import cn.com.pinai.center.repository.MaterialProductRepository;
import cn.com.pinai.core.constant.CustomSwitchEnum;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollectionUtil;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 电阻报工分机
 *
 * @author pinai
 * @date 2022/01/15
 */
@Extension(bizId = ReportTypeConstant.RESISTOR)
public class ResistanceReportExtPnt extends AbstractRepeatReportExtPnt<ResistanceReportEntity> {

    @Resource
    private CodeRepaintRepository codeRepaintRepository;

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Resource
    private CustomSwitchRepository customSwitchRepository;

    @Override
    public void beforeReportGenerate(ResistanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        reportEntity.setPressFitGenerateResult(false);
        // 电阻初判扫码前信息同步到压合报工
        // 同步时间 电阻初判后 1-2分钟（不许出现规律性时间）
        if (reportEntity.getProductionOrder().getMachineTypeName().contains("EC1907")) {
            CustomSwitchEntity customSwitchEntity = customSwitchRepository.getOneByCategory(CustomSwitchEnum.压合自动生成.getCategory());
            //压合自动生成开关
            if (customSwitchEntity!=null && YesOrNotEnum.YES.getStatus().equals(customSwitchEntity.getStatus())) {
                //查询电阻报工记录
                List<MaterialProduceReportEntity> resistanceRecord = materialProduceReportRepository.getAllResistanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                if (resistanceRecord.size() <= 0) {
                    //查询压合报工记录
                    List<MaterialProduceReportEntity> pressFitRecord = materialProduceReportRepository.getAllPressFitRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                    if(pressFitRecord.size() <= 0){
                        //生成压合报工记录
                        reportEntity.setPressFitGenerateResult(super.addPressFitReport(baseMaterialProduceReportEntity, reportEntity));
                    }
                }
            }
        }
    }

    @Override
    protected void checkPreviousProduce(ResistanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 执行过的工序列表
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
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

            // 判断当前工序有没有执行
            //压合报工自动生成处理
            if("589".equals(processEntity.getWorkProcessCode()) && reportEntity.getPressFitGenerateResult()){

            }else {
                // 获取当前工序的报工列表
                List<MaterialProduceReportEntity> materialProduceReportEntities = oldReportList.stream()
                        .filter(oldProduce -> processEntity.getWorkProcessCode().equals(oldProduce.getProcedureCode()))
                        .collect(Collectors.toList());
                Assert.notEmpty(materialProduceReportEntities, ReportResponseCode.PREVIOUS_STEP_NOT_EXECUTED,
                        processEntity.getWorkProcessName());
                // 判断当前工序有没有OK
                boolean previousProducePassed = OkNgEnum.OK.getCode().equals(materialProduceReportEntities
                        .get(materialProduceReportEntities.size() - 1).getResult());
                Assert.isTrue(previousProducePassed, ReportResponseCode.PREVIOUS_STEP_NG,
                        processEntity.getWorkProcessName());
            }
        }
    }

    @Override
    protected void checkRepeatReport(ResistanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> resistanceRecord = materialProduceReportRepository.getAllResistanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        Assert.isFalse(resistanceRecord.size() >= 2, ReportResponseCode.RESISTANCE_REPORT_REPEAT, baseMaterialProduceReportEntity.getMaterialProductionCode());
        if (resistanceRecord.size() == 1) {
            //复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(resistanceRecord.get(0).getOperationTime()), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
            //后面工序报工后不可复判
            MaterialProductEntity materialProductEntity = materialProductRepository.getOne(baseMaterialProduceReportEntity.getMaterialProductionCode());
            Assert.isFalse(!materialProductEntity.getCurrentProcedure().equals(resistanceRecord.get(resistanceRecord.size()-1).getProcedureCode()), ReportResponseCode.REPEAT_JUDGMENT_ERROR);
            StpUtil.checkPermission("DoubleCheck");
        }
    }

    @Override
    protected void increOrderOkQty(ResistanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //复判需要处理重复报工问题
        List<MaterialProduceReportEntity> resistanceRecord = materialProduceReportRepository.getAllResistanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        if (resistanceRecord.size() > 1) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void increOrderNgQty(ResistanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> resistanceRecord = materialProduceReportRepository.getAllResistanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        if (resistanceRecord.size() > 1) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);

    }

    @Override
    protected void reportOk(ResistanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.reportOk(baseMaterialProduceReportEntity, reportEntity);

        // 每次电测时需检查该序列号是否是第二次报工:
        // 如是：
        //      获取该序列号第一次报工结果，
        //      取第一次报工结果的副序列号字段赋值给本次报工的副序列号字段
        // 如不是：
        //      将本次报工的序列号作为新序列号字段到喷码重绘列表中查询，
        //      取查询结果原序列号字段，到电阻报工列表中查询报工数据，
        //      取电阻报工数据中最早的一条，
        //      取该条数据的副序列号字段赋值给本次报工的序列号数据中的副序列号字段
        //
        if ("flexmode".equals(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary())) {
            List<MaterialProduceReportEntity> resistanceRecord = materialProduceReportRepository.getAllResistanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode())
                    .stream().sorted(Comparator.comparing(MaterialProduceReportEntity::getOperationTime, Comparator.naturalOrder())).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(resistanceRecord)) {
                if (resistanceRecord.size() == 2) {
                    // 代表是第二次报工
                    materialProduceReportRepository.updateMaterialProductionCodeAuxiliary(reportEntity.getCurrentReport().getReportId(), resistanceRecord.get(0).getMaterialProductionCodeAuxiliary());
                } else if (resistanceRecord.size() == 1) {
                    // 代表是首次报工
                    List<CodeRepaintEntity> codeRepaintRecords = codeRepaintRepository.getListByNewProductionCode(reportEntity.getCurrentReport().getMaterialProductionCode());
                    if (CollectionUtil.isNotEmpty(codeRepaintRecords)) {
                        resistanceRecord = materialProduceReportRepository.getDeletedResistanceRecordByProductionCode(codeRepaintRecords.get(0).getOldProductionCode());
                        if (CollectionUtil.isNotEmpty(resistanceRecord)) {
                            materialProduceReportRepository.updateMaterialProductionCodeAuxiliary(reportEntity.getCurrentReport().getReportId(), resistanceRecord.get(0).getMaterialProductionCodeAuxiliary());
                        }
                    }
                }
                //更新焊盘检测操作时间
                materialProduceReportRepository.updatePadCheckTime(baseMaterialProduceReportEntity.getMaterialProductionCode());
            }
        }else{
            CustomSwitchEntity customSwitchEntity = customSwitchRepository.getOneByCategory(CustomSwitchEnum.焊盘自动生成.getCategory());
            //设备复判开关开启，且为设备初判，且为NG，则进行复判
            if(customSwitchEntity!=null && YesOrNotEnum.YES.getStatus().equals(customSwitchEntity.getStatus())){
                //焊盘检测
                super.addPadCheck(baseMaterialProduceReportEntity,reportEntity);
                super.reportOk(baseMaterialProduceReportEntity, reportEntity);
            }

        }
    }

}

