package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.GaugeReportRecordFeign;
import cn.com.pinai.center.bean.api.req.GaugeReportRecordPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeReportRecordOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.GAUGE_REPORT_RECORD_EXPORT)
public class GaugeReportRecordExcelExportHandler implements ExcelExportHandler<GaugeReportRecordOutput, GaugeReportRecordPageQueryReq> {

    @Resource
    private GaugeReportRecordFeign gaugeReportRecordFeign;

    @Override
    public Class<GaugeReportRecordOutput> getHeadClass() {
        return GaugeReportRecordOutput.class;
    }

    @Override
    public Class<GaugeReportRecordPageQueryReq> getParamClass() {
        return GaugeReportRecordPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "治具报工记录列表";
    }

    @Override
    public FmExportApi<GaugeReportRecordOutput, GaugeReportRecordPageQueryReq> getExportApi() {
        return gaugeReportRecordFeign;
    }
}
