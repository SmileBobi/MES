package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportLaserReport;
import cn.com.pinai.user.feign.ExcelImportLaserReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.LASER_REPORT_IMPORT)
public class LaserReportExcelImportHandler implements ExcelImportHandler<ExcelImportLaserReport> {

    @Resource
    private ExcelImportLaserReportFeign excelImportLaserReportFeign;

    @Override
    public Class<ExcelImportLaserReport> getHeadClass() {
        return ExcelImportLaserReport.class;
    }

    @Override
    public FmImportApi<ExcelImportLaserReport> getImportApi() {
        return excelImportLaserReportFeign;
    }
}
