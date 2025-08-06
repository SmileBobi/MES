package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportResistanceReport;
import cn.com.pinai.user.feign.ExcelImportResistanceReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.RESISTANCE_REPORT_IMPORT)
public class ResistanceReportExcelImportHandler implements ExcelImportHandler<ExcelImportResistanceReport> {

    @Resource
    private ExcelImportResistanceReportFeign excelImportMaterialFeign;

    @Override
    public Class<ExcelImportResistanceReport> getHeadClass() {
        return ExcelImportResistanceReport.class;
    }

    @Override
    public FmImportApi<ExcelImportResistanceReport> getImportApi() {
        return excelImportMaterialFeign;
    }
}
