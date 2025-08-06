package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ScanCodeReportFeign;
import cn.com.pinai.center.bean.api.req.ScanCodeReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScanCodeReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.SCAN_CODE_REPORT_EXPORT)
public class ScanCodeReportExcelExportHandler implements ExcelExportHandler<ScanCodeReportOutput, ScanCodeReportPageQueryReq> {

    @Resource
    private ScanCodeReportFeign scanCodeReportFeign;

    @Override
    public Class<ScanCodeReportOutput> getHeadClass() {
        return ScanCodeReportOutput.class;
    }

    @Override
    public Class<ScanCodeReportPageQueryReq> getParamClass() {
        return ScanCodeReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "扫码报工列表";
    }

    @Override
    public FmExportApi<ScanCodeReportOutput, ScanCodeReportPageQueryReq> getExportApi() {
        return scanCodeReportFeign;
    }
}
