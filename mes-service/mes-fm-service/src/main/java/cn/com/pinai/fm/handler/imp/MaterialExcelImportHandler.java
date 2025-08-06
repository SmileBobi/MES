package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.feign.ExcelImportMaterialFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.MATERIAL_ORDER)
public class MaterialExcelImportHandler implements ExcelImportHandler<ExcelImportMaterial> {

    @Resource
    private ExcelImportMaterialFeign excelImportMaterialFeign;

    @Override
    public Class<ExcelImportMaterial> getHeadClass() {
        return ExcelImportMaterial.class;
    }

    @Override
    public FmImportApi<ExcelImportMaterial> getImportApi() {
        return excelImportMaterialFeign;
    }
}
