package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.enums.RepeatJudgmentStatusEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import com.mysql.cj.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * Chip报工分机
 *
 * @author sw
 * @date 2023/10/12
 */
@Extension(bizId = ReportTypeConstant.CHIP)
public class ChipReportExtPnt extends AbstractReportExtPnt<ChipReportEntity> {
    @Resource
    private ProductionErrorRepository productionErrorRepository;

    @Override
    protected void checkRepeatReport(ChipReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //异常编码校验
        if(OkNgEnum.NG.getCode().equals(baseMaterialProduceReportEntity.getResult())){
            Assert.isFalse(StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getErrorCode()),ReportResponseCode.ERROR_CODE_IS_NULL);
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
            List<MaterialProduceReportEntity> CCDRecord = materialProduceReportRepository.getAllChipRecordByProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());

            Assert.isFalse(CCDRecord.size() == RepeatJudgmentStatusEnum.ERROR_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.UNBOUND_REPORT_REPEAT_JUDGMENT);
            Assert.isFalse(CCDRecord.size() > RepeatJudgmentStatusEnum.DEFAULT_REPEAT_JUDGMENT.getStatus(), ReportResponseCode.DEFAULT_REPORT_REPEAT_JUDGMENT);

            //复判不可超过12h
            Assert.isFalse(!DateHelper.repeatJudgmentTimeout(CCDRecord.get(0).getOperationTime()), ReportResponseCode.REPEAT_JUDGMENT_TIMEOUT);
        }
    }


    @Override
    protected void increOrderOkQty(ChipReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //复判需要处理重复报工问题
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void increOrderNgQty(ChipReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        if (CCDOperationTypeEnum.REPEAT_JUDGMENT.getType().equals(baseMaterialProduceReportEntity.getOperationType())) {
            super.handleRepeatReport(reportEntity);
        }
        super.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);
    }

    @Override
    protected void beforeReport(ChipReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }

}
