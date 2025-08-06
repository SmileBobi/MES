package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportPullTestData;
import cn.com.pinai.user.feign.ExcelImportPullTestDataFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.PULL_TEST_DATA)
public class PullTestDataExcelImportHandler implements ExcelBatchImportHandler<ExcelImportPullTestData> {

    @Resource
    private ExcelImportPullTestDataFeign excelImportPullTestDataFeign;

    @Override
    public Class<ExcelImportPullTestData> getHeadClass() {
        return ExcelImportPullTestData.class;
    }

    @Override
    public FmBatchImportApi<ExcelImportPullTestData> getBatchImportApi() {
        return excelImportPullTestDataFeign;
    }
}
