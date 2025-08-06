package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.user.api.req.ExcelExportTestPageQuery;
import cn.com.pinai.user.api.resp.ExcelExportTest;
import cn.com.pinai.user.feign.ExcelTestFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.TEST_EXPORT)
public class TestExcelExportHandler implements ExcelExportHandler<ExcelExportTest, ExcelExportTestPageQuery> {

    @Resource
    private ExcelTestFeign excelTestFeign;

    @Override
    public Class<ExcelExportTest> getHeadClass() {
        return ExcelExportTest.class;
    }

    @Override
    public Class<ExcelExportTestPageQuery> getParamClass() {
        return ExcelExportTestPageQuery.class;
    }

    @Override
    public FmExportApi<ExcelExportTest, ExcelExportTestPageQuery> getExportApi() {
        return excelTestFeign;
    }

    @Override
    public String getFileName() {
        return "测试导出文件";
    }
}
