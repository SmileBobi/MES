package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportCCDReport;
import cn.com.pinai.user.feign.ExcelImportCCDReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.CCD_REPORT_IMPORT)
public class CCDReportExcelImportHandler implements ExcelImportHandler<ExcelImportCCDReport> {

    @Resource
    private ExcelImportCCDReportFeign excelImportCCDReportFeign;

    @Override
    public Class<ExcelImportCCDReport> getHeadClass() {
        return ExcelImportCCDReport.class;
    }

    @Override
    public FmImportApi<ExcelImportCCDReport> getImportApi() {
        return excelImportCCDReportFeign;
    }
}
