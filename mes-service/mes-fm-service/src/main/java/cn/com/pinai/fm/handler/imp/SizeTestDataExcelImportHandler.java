package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.feign.ExcelImportSizeTestDataFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.SIZE_TEST_DATA)
public class SizeTestDataExcelImportHandler implements ExcelBatchImportHandler<ExcelImportSizeTestData> {

    @Resource
    private ExcelImportSizeTestDataFeign excelImportSizeTestDataFeign;

    @Override
    public Class<ExcelImportSizeTestData> getHeadClass() {
        return ExcelImportSizeTestData.class;
    }

    @Override
    public FmBatchImportApi<ExcelImportSizeTestData> getBatchImportApi() {
        return excelImportSizeTestDataFeign;
    }
}
