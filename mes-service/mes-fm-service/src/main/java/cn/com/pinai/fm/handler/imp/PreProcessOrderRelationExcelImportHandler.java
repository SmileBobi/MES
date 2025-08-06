package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportPreProcessOrderRelation;
import cn.com.pinai.user.feign.ExcelImportPreProcessOrderRelationFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.PRE_PROCESS_ORDER_RELATION_IMPORT)
public class PreProcessOrderRelationExcelImportHandler implements ExcelImportHandler<ExcelImportPreProcessOrderRelation> {

    @Resource
    private ExcelImportPreProcessOrderRelationFeign excelImportPreProcessOrderRelationFeign;

    @Override
    public Class<ExcelImportPreProcessOrderRelation> getHeadClass() {
        return ExcelImportPreProcessOrderRelation.class;
    }

    @Override
    public FmImportApi<ExcelImportPreProcessOrderRelation> getImportApi() {
        return excelImportPreProcessOrderRelationFeign;
    }
}
