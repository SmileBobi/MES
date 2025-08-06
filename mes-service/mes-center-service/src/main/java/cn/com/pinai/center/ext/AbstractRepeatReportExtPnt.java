package cn.com.pinai.center.ext;

import cn.com.pinai.center.bean.entity.BaseMaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.ReportEntity;
import cn.hutool.core.collection.CollectionUtil;

import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractRepeatReportExtPnt<T extends BaseMaterialProduceReportEntity> extends AbstractReportExtPnt<T> {

    @Override
    protected void checkRepeatReport(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
    }

    @Override
    protected void increOrderOkQty(T baseMaterialProduceReportEntity,ReportEntity reportEntity) {
        // 处理重复报工
        super.handleRepeatReport(reportEntity);
        super.increOrderOkQty(baseMaterialProduceReportEntity,reportEntity);
    }

    @Override
    protected void increOrderNgQty(T baseMaterialProduceReportEntity,ReportEntity reportEntity) {
        super.handleRepeatReport(reportEntity);
        super.increOrderNgQty(baseMaterialProduceReportEntity,reportEntity);
    }

    @Override
    protected void beforeReport(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        MaterialProduceReportEntity lastReportDetail = getLastReport(oldReportList,
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            materialProduceReportRepository.updateRecordSign(lastReportDetail.getReportId());
        }
    }

}
