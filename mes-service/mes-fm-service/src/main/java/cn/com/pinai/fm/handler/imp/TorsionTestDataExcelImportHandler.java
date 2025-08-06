package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportTorsionTestData;
import cn.com.pinai.user.feign.ExcelImportTorsionTestDataFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.TORSION_TEST_DATA)
public class TorsionTestDataExcelImportHandler implements ExcelBatchImportHandler<ExcelImportTorsionTestData> {

    @Resource
    private ExcelImportTorsionTestDataFeign excelImportTorsionTestDataFeign;

    @Override
    public Class<ExcelImportTorsionTestData> getHeadClass() {
        return ExcelImportTorsionTestData.class;
    }

    @Override
    public FmBatchImportApi<ExcelImportTorsionTestData> getBatchImportApi() {
        return excelImportTorsionTestDataFeign;
    }
}
