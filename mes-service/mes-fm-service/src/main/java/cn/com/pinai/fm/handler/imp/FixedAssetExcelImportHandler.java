package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportFixedAsset;
import cn.com.pinai.user.feign.ExcelImportFixedAssetFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.FIXED_ASSET_IMPORT)
public class FixedAssetExcelImportHandler implements ExcelImportHandler<ExcelImportFixedAsset> {

    @Resource
    private ExcelImportFixedAssetFeign excelImportFixedAssetFeign;

    @Override
    public Class<ExcelImportFixedAsset> getHeadClass() {
        return ExcelImportFixedAsset.class;
    }

    @Override
    public FmImportApi<ExcelImportFixedAsset> getImportApi() {
        return excelImportFixedAssetFeign;
    }
}
