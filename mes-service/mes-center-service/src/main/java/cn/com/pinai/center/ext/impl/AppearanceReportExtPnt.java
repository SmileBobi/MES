package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.enums.RepeatJudgmentStatusEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.SolderPadMaterialPointRepository;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import com.mysql.cj.util.StringUtils;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 总检报告分机
 *
 * @author pinai
 * @date 2022/01/15
 */
@Extension(bizId = ReportTypeConstant.APPEARANCE)
public class AppearanceReportExtPnt extends AbstractReportExtPnt<ProductAppearanceReportEntity> {
    @Resource
    private ProductionErrorRepository productionErrorRepository;
    @Resource
    private SolderPadMaterialPointRepository materialPointRepository;

    @Override
    protected void checkPreviousProduce(ProductAppearanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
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
            // 获取当前工序的报工列表
            List<MaterialProduceReportEntity> materialProduceReportEntities = oldReportList.stream()
                    .filter(oldProduce -> processEntity.getWorkProcessCode().equals(oldProduce.getProcedureCode()))
                    .collect(Collectors.toList());
            // 判断当前工序有没有执行
            Assert.notEmpty(materialProduceReportEntities, ReportResponseCode.PREVIOUS_STEP_NOT_EXECUTED,
                    processEntity.getWorkProcessName());

            if ("焊盘检测".equals(processEntity.getWorkProcessName())) {
                // 开裂检测校验         初判：判断哪几个点是ng，哪几个点未做（目前点位只有123456六个点位） ;复判：只判断哪几个点是ng
                checkCrack(baseMaterialProduceReportEntity.getMaterialProductionCode());
            } else {
                // 判断当前工序有没有OK
                boolean previousProducePassed = OkNgEnum.OK.getCode().equals(materialProduceReportEntities
                        .get(materialProduceReportEntities.size() - 1).getResult());
                Assert.isTrue(previousProducePassed, ReportResponseCode.PREVIOUS_STEP_NG,
                        processEntity.getWorkProcessName());
            }
        }
    }

    private void checkCrack(String materialProductionCode) {
        // 开裂检测校验         初判：判断哪几个点是ng，哪几个点未做（目前点位只有123456六个点位） ;复判：只判断哪几个点是ng
        List<MaterialProduceReportEntity> crackRecord = materialProduceReportRepository.getAllCrackRecordByProductionCode(materialProductionCode);
        if (crackRecord.size() > 0) {
            MaterialProduceReportEntity crackLatestRecord = crackRecord.get(0);
            // 查询t_material_point记录------子表点位信息
            List<SolderPadMaterialPointEntity> pointRecord = materialPointRepository.listByMaterialProductionCodeAndOperationType(crackLatestRecord.getMaterialProductionCode(), crackLatestRecord.getOperationType());
            if (pointRecord.size() > 0) {
                // 正常报工的数据
                // ng的数据
                List<SolderPadMaterialPointEntity> ngRecord = pointRecord.stream().filter(x -> x.getResult().equals(OkNgEnum.NG.getCode())).collect(Collectors.toList());
                // ng的点位
                StringBuffer ngPoint = new StringBuffer();
                if (ngRecord.size() > 0) {
                    ngRecord.forEach((x) -> {
                        ngPoint.append("点位" + x.getPointId() + "、");
                    });
                    // NG点位校验
                    Assert.isFalse(ngPoint.length() > 0, ReportResponseCode.SOLDER_DETECTION_NG_POINT, ngPoint.substring(0, ngPoint.length() - 1));
                }


                if (CCDOperationTypeEnum.FIRST_JUDGMENT.getType().equals(crackLatestRecord.getOperationType())) {
                    // 未做的点位
                    StringBuffer todoPoint = new StringBuffer();
                    if (pointRecord.size() < pointRecord.get(0).getReportCount()) {

                        // 说明有未做的点位
                        // 已经报工的点位
                        List<String> crackPointList = pointRecord.stream().map(SolderPadMaterialPointEntity::getPointId).collect(Collectors.toList());
                        // 根据报工总次数动态生成点位list
                        List<String> pointList = new ArrayList<>();
                        for (int i = 1; i <= pointRecord.get(0).getReportCount(); i++) {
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
                            Assert.isFalse(todoPoint.length() > 0, ReportResponseCode.SOLDER_DETECTION_TO_DO_POINT, todoPoint.substring(0, todoPoint.length() - 1));
                        }
                    }
                }
            } else {
                // 导入的数据
                Assert.isFalse(OkNgEnum.NG.getCode().equals(crackLatestRecord.getResult()), ReportResponseCode.SOLDER_DETECTION_NG);
            }

        }
    }

    @Override
    protected void checkRepeatReport(ProductAppearanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //异常编码校验
        if(OkNgEnum.NG.getCode().equals(baseMaterialProduceReportEntity.getResult())){
            Assert.isFalse(StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getErrorCode()),ReportResponseCode.ERROR_CODE_IS_NULL,baseMaterialProduceReportEntity.getErrorCode());
            ProductionErrorEntity errorEntity = productionErrorRepository.getOne(baseMaterialProduceReportEntity.getErrorCode());
            Assert.isFalse(errorEntity == null,ReportResponseCode.ERROR_CODE_NOT_EXIST,baseMaterialProduceReportEntity.getErrorCode());
            Assert.isFalse(!baseMaterialProduceReportEntity.getErrorCode().equals(errorEntity.getErrorCode()),ReportResponseCode.ERROR_CODE_NOT_EXIST,baseMaterialProduceReportEntity.getErrorCode());
        }

        //初判
        if (CCDOperationTypeEnum.FIRST_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.checkRepeatReport(baseMaterialProduceReportEntity, reportEntity);
        }

        //复判
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            List<MaterialProduceReportEntity> inspectionRecord = materialProduceReportRepository.getAllAppearanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());

            Assert.isFalse(inspectionRecord.size() == RepeatJudgmentStatusEnum.ERROR_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.UNBOUND_REPORT_REPEAT_JUDGMENT);
            Assert.isFalse(inspectionRecord.size() > RepeatJudgmentStatusEnum.DEFAULT_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.DEFAULT_REPORT_REPEAT_JUDGMENT);

            //复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(inspectionRecord.get(0).getOperationTime()), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
      }
    }

    @Override
    protected void increOrderOkQty(ProductAppearanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //复判需要处理重复报工问题
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void increOrderNgQty(ProductAppearanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);

    }

    @Override
    protected void beforeReport(ProductAppearanceReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }
}
