package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportAppearanceReport;
import cn.com.pinai.user.feign.ExcelImportAppearanceReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.APPEARANCE_REPORT_IMPORT)
public class AppearanceReportExcelImportHandler implements ExcelImportHandler<ExcelImportAppearanceReport> {

    @Resource
    private ExcelImportAppearanceReportFeign excelImportAppearanceReportFeign;

    @Override
    public Class<ExcelImportAppearanceReport> getHeadClass() {
        return ExcelImportAppearanceReport.class;
    }

    @Override
    public FmImportApi<ExcelImportAppearanceReport> getImportApi() {
        return excelImportAppearanceReportFeign;
    }
}
