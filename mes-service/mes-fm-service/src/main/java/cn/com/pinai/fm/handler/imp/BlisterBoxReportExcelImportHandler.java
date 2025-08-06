package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportBlisterBoxReport;
import cn.com.pinai.user.feign.ExcelImportBlisterBoxReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.BLISTER_BOX_REPORT_IMPORT)
public class BlisterBoxReportExcelImportHandler implements ExcelImportHandler<ExcelImportBlisterBoxReport> {

    @Resource
    private ExcelImportBlisterBoxReportFeign excelImportBlisterBoxReportFeign;

    @Override
    public Class<ExcelImportBlisterBoxReport> getHeadClass() {
        return ExcelImportBlisterBoxReport.class;
    }

    @Override
    public FmImportApi<ExcelImportBlisterBoxReport> getImportApi() {
        return excelImportBlisterBoxReportFeign;
    }
}
