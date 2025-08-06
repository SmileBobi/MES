package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportPackageCode;
import org.springframework.stereotype.Component;

@Component(FmTaskIdentifier.PACKAGE_CODE_QUERY_IMPORT)
public class PackageCodeExcelImportHandler implements ExcelImportHandler<ExcelImportPackageCode> {
    @Override
    public Class<ExcelImportPackageCode> getHeadClass() {
        return ExcelImportPackageCode.class;
    }

    @Override
    public FmImportApi<ExcelImportPackageCode> getImportApi() {
        return null;
    }

}
