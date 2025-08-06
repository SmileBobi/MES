package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportWeldReport;
import cn.com.pinai.user.feign.ExcelImportWeldReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.WELD_REPORT_IMPORT)
public class WeldReportExcelImportHandler implements ExcelImportHandler<ExcelImportWeldReport> {

    @Resource
    private ExcelImportWeldReportFeign excelImportWeldReportFeign;

    @Override
    public Class<ExcelImportWeldReport> getHeadClass() {
        return ExcelImportWeldReport.class;
    }

    @Override
    public FmImportApi<ExcelImportWeldReport> getImportApi() {
        return excelImportWeldReportFeign;
    }
}
