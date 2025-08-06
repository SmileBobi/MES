package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportChipReport;
import cn.com.pinai.user.feign.ExcelImportChipReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.CHIP_REPORT_IMPORT)
public class ChipReportExcelImportHandler implements ExcelImportHandler<ExcelImportChipReport> {

    @Resource
    private ExcelImportChipReportFeign excelImportChipReportFeign;

    @Override
    public Class<ExcelImportChipReport> getHeadClass() {
        return ExcelImportChipReport.class;
    }

    @Override
    public FmImportApi<ExcelImportChipReport> getImportApi() {
        return excelImportChipReportFeign;
    }
}
