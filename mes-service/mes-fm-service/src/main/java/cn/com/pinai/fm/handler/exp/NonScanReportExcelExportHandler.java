package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.NonScanReportFeign;
import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.NON_SCAN_REPORT_EXPORT)
public class NonScanReportExcelExportHandler implements ExcelExportHandler<NonScanReportOutput, NonScanReportReq> {

    @Resource
    private NonScanReportFeign nonScanReportFeign;

    @Override
    public Class<NonScanReportOutput> getHeadClass() {
        return NonScanReportOutput.class;
    }

    @Override
    public Class<NonScanReportReq> getParamClass() {
        return NonScanReportReq.class;
    }

    @Override
    public String getFileName() {
        return "非扫码报工列表";
    }

    @Override
    public FmExportApi<NonScanReportOutput, NonScanReportReq> getExportApi() {
        return nonScanReportFeign;
    }
}
