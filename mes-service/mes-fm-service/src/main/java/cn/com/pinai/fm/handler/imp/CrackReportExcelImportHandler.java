package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportCrackReport;
import cn.com.pinai.user.feign.ExcelImportCrackReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.CRACK_REPORT_IMPORT)
public class CrackReportExcelImportHandler implements ExcelImportHandler<ExcelImportCrackReport> {

    @Resource
    private ExcelImportCrackReportFeign excelImportCrackReportFeign;

    @Override
    public Class<ExcelImportCrackReport> getHeadClass() {
        return ExcelImportCrackReport.class;
    }

    @Override
    public FmImportApi<ExcelImportCrackReport> getImportApi() {
        return excelImportCrackReportFeign;
    }
}
