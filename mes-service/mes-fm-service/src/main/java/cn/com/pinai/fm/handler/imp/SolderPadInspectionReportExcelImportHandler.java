package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportSolderPadInspectionReport;
import cn.com.pinai.user.feign.ExcelImportSolderPadInspectionReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.SOLDER_PAD_INSPECTION_IMPORT)
public class SolderPadInspectionReportExcelImportHandler implements ExcelImportHandler<ExcelImportSolderPadInspectionReport> {

    @Resource
    private ExcelImportSolderPadInspectionReportFeign excelImportSolderPadInspectionReportFeign;

    @Override
    public Class<ExcelImportSolderPadInspectionReport> getHeadClass() {
        return ExcelImportSolderPadInspectionReport.class;
    }

    @Override
    public FmImportApi<ExcelImportSolderPadInspectionReport> getImportApi() {
        return excelImportSolderPadInspectionReportFeign;
    }
}
