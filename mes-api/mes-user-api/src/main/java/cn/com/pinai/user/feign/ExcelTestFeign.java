package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportTest;
import cn.com.pinai.user.api.req.ExcelExportTestPageQuery;
import cn.com.pinai.user.api.resp.ExcelExportTest;
import cn.com.pinai.user.feign.fallback.ExcelImportTestFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@FeignClient(value = FeignNameConstants.USER, contextId = "ExcelImportTestFeign", fallbackFactory = ExcelImportTestFallbackFactory.class)
public interface ExcelTestFeign extends FmImportApi<ExcelImportTest>, FmExportApi<ExcelExportTest, ExcelExportTestPageQuery> {

    @Override
    @PostMapping("user/excel/import/test")
    Response importSingleData(ExcelImportTest data);

    @Override
    @PostMapping("user/excel/export/test")
    Response<PageResult<ExcelExportTest>> pageQuery(ExcelExportTestPageQuery param);

    @Override
    @PostMapping("user/excel/export/newTest")
    Response<List<ExcelExportTest>> queryList(ExcelExportTestPageQuery param);
}
