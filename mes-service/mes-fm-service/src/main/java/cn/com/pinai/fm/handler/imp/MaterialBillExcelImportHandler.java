package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportMaterialBill;
import cn.com.pinai.user.feign.ExcelImportMaterialBillFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.MATERIAL_BILL_IMPORT)
public class MaterialBillExcelImportHandler implements ExcelImportHandler<ExcelImportMaterialBill> {

    @Resource
    private ExcelImportMaterialBillFeign excelImportMaterialFeign;

    @Override
    public Class<ExcelImportMaterialBill> getHeadClass() {
        return ExcelImportMaterialBill.class;
    }

    @Override
    public FmImportApi<ExcelImportMaterialBill> getImportApi() {
        return excelImportMaterialFeign;
    }
}
