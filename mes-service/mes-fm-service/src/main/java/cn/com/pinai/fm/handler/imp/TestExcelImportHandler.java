package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.user.api.excel.ExcelImportTest;
import cn.com.pinai.user.feign.ExcelTestFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.TEST_IMPORT)
public class TestExcelImportHandler implements ExcelImportHandler<ExcelImportTest> {

    @Resource
    private ExcelTestFeign excelImportTestFeign;

    @Override
    public Class<ExcelImportTest> getHeadClass() {
        return ExcelImportTest.class;
    }

    @Override
    public FmImportApi<ExcelImportTest> getImportApi() {
        return excelImportTestFeign;
    }
}
