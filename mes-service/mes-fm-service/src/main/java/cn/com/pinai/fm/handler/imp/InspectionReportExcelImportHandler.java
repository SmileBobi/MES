package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportInspectionReport;
import cn.com.pinai.user.feign.ExcelImportInspectionReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.INSPECTION_REPORT_IMPORT)
public class InspectionReportExcelImportHandler implements ExcelImportHandler<ExcelImportInspectionReport> {

    @Resource
    private ExcelImportInspectionReportFeign excelImportInspectionReportFeign;

    @Override
    public Class<ExcelImportInspectionReport> getHeadClass() {
        return ExcelImportInspectionReport.class;
    }

    @Override
    public FmImportApi<ExcelImportInspectionReport> getImportApi() {
        return excelImportInspectionReportFeign;
    }
}
