package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.GaugeReportRecordFeign;
import cn.com.pinai.center.api.feign.WarningStatisticsFeign;
import cn.com.pinai.center.bean.api.req.GaugeReportRecordPageQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeReportRecordOutput;
import cn.com.pinai.center.bean.api.resp.WorkProcedureWarningStatisticsOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.WARNING_STATISTICS_EXPORT)
public class WarningStatisticsExcelExportHandler implements ExcelExportHandler<WorkProcedureWarningStatisticsOutput, WorkProcedureWarningStatisticsPageQueryReq> {

    @Resource
    private WarningStatisticsFeign warningStatisticsFeign;

    @Override
    public Class<WorkProcedureWarningStatisticsOutput> getHeadClass() {
        return WorkProcedureWarningStatisticsOutput.class;
    }

    @Override
    public Class<WorkProcedureWarningStatisticsPageQueryReq> getParamClass() {
        return WorkProcedureWarningStatisticsPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "工序预警统计列表";
    }

    @Override
    public FmExportApi<WorkProcedureWarningStatisticsOutput, WorkProcedureWarningStatisticsPageQueryReq> getExportApi() {
        return warningStatisticsFeign;
    }
}
