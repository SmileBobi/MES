package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportPressFitReport;
import cn.com.pinai.user.feign.ExcelImportPressFitReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.PRESS_FIT_REPORT_IMPORT)
public class PressFitReportExcelImportHandler implements ExcelImportHandler<ExcelImportPressFitReport> {

    @Resource
    private ExcelImportPressFitReportFeign excelImportPressFitReportFeign;

    @Override
    public Class<ExcelImportPressFitReport> getHeadClass() {
        return ExcelImportPressFitReport.class;
    }

    @Override
    public FmImportApi<ExcelImportPressFitReport> getImportApi() {
        return excelImportPressFitReportFeign;
    }
}
