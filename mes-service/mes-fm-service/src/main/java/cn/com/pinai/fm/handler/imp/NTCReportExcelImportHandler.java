package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportNTCReport;
import cn.com.pinai.user.feign.ExcelImportNTCReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.NTC_REPORT_IMPORT)
public class NTCReportExcelImportHandler implements ExcelImportHandler<ExcelImportNTCReport> {

    @Resource
    private ExcelImportNTCReportFeign excelImportNTCReportFeign;

    @Override
    public Class<ExcelImportNTCReport> getHeadClass() {
        return ExcelImportNTCReport.class;
    }

    @Override
    public FmImportApi<ExcelImportNTCReport> getImportApi() {
        return excelImportNTCReportFeign;
    }
}
