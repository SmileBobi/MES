package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.enums.RepeatJudgmentStatusEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.CustomSwitchRepository;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.constant.CustomSwitchEnum;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.hutool.core.collection.CollectionUtil;
import com.mysql.cj.util.StringUtils;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 总检报告分机
 *
 * @author pinai
 * @date 2022/01/15
 */
@Extension(bizId = ReportTypeConstant.INSPECTION)
public class InspectionReportExtPnt extends AbstractReportExtPnt<ProductInspectionReportEntity> {
    @Resource
    private ProductionErrorRepository productionErrorRepository;

    @Resource
    private CustomSwitchRepository customSwitchRepository;

    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Override
    protected void checkRepeatReport(ProductInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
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
            List<MaterialProduceReportEntity> inspectionRecord = materialProduceReportRepository.getAllInspectionRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());

            Assert.isFalse(inspectionRecord.size() == RepeatJudgmentStatusEnum.ERROR_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.UNBOUND_REPORT_REPEAT_JUDGMENT);
            Assert.isFalse(inspectionRecord.size() > RepeatJudgmentStatusEnum.DEFAULT_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.DEFAULT_REPORT_REPEAT_JUDGMENT);

            //复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(inspectionRecord.get(0).getOperationTime()), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
      }
    }

    @Override
    protected void increOrderOkQty(ProductInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //复判需要处理重复报工问题
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void increOrderNgQty(ProductInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);

    }

    @Override
    protected void beforeReport(ProductInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }

    @Override
    protected void reportOk(ProductInspectionReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.reportOk(baseMaterialProduceReportEntity, reportEntity);

        // 总检初判扫码后信息同步到FQC
        // 同步时间 总检扫码后 5-30分钟（不许出现规律性时间）
        if (reportEntity.getProductionOrder().getMachineTypeName().contains("EC")) {
            CustomSwitchEntity customSwitchEntity = customSwitchRepository.getOneByCategory(CustomSwitchEnum.FQC自动生成开关.getCategory());
            //FOC复判开关开启
            if (customSwitchEntity!=null && YesOrNotEnum.YES.getStatus().equals(customSwitchEntity.getStatus())) {
                //查询FQC报工记录
                List<MaterialProduceReportEntity> inspectionRecord = materialProduceReportRepository.getAllAppearanceRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                if(inspectionRecord.size() <= 0){
                    //生成FQC
                    super.addFQCReport(baseMaterialProduceReportEntity,reportEntity);
                    super.reportOk(baseMaterialProduceReportEntity, reportEntity);
                }
            }
        }
    }

}
