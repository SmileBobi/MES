package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportPackageReport;
import cn.com.pinai.user.feign.ExcelImportPackageReportFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.PACKAGE_REPORT_IMPORT)
public class PackageReportExcelImportHandler implements ExcelImportHandler<ExcelImportPackageReport> {

    @Resource
    private ExcelImportPackageReportFeign excelImportPackageReportFeign;

    @Override
    public Class<ExcelImportPackageReport> getHeadClass() {
        return ExcelImportPackageReport.class;
    }

    @Override
    public FmImportApi<ExcelImportPackageReport> getImportApi() {
        return excelImportPackageReportFeign;
    }
}
