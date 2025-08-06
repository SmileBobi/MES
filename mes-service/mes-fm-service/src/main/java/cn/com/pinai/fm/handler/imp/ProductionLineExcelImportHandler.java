package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.user.api.excel.ExcelImportProductionLineOrder;
import cn.com.pinai.user.feign.ExcelImportProductionLineFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.PRODUCTION_LINE_ORDER)
public class ProductionLineExcelImportHandler implements ExcelImportHandler<ExcelImportProductionLineOrder> {

    @Resource
    private ExcelImportProductionLineFeign excelImportProductionLineFeign;

    @Override
    public Class<ExcelImportProductionLineOrder> getHeadClass() {
        return ExcelImportProductionLineOrder.class;
    }

    @Override
    public FmImportApi<ExcelImportProductionLineOrder> getImportApi() {
        return excelImportProductionLineFeign;
    }
}
