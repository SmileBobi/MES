package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportTest;
import cn.com.pinai.user.api.req.ExcelExportTestPageQuery;
import cn.com.pinai.user.api.resp.ExcelExportTest;
import cn.com.pinai.user.feign.ExcelTestFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExcelImportTestFallbackFactory implements FallbackFactory<ExcelTestFeign> {
    @Override
    public ExcelTestFeign create(Throwable cause) {
        return new ExcelTestFeign() {
            @Override
            public Response<PageResult<ExcelExportTest>> pageQuery(ExcelExportTestPageQuery param) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }

            @Override
            public Response<List<ExcelExportTest>> queryList(ExcelExportTestPageQuery param) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }

            @Override
            public Response importSingleData(ExcelImportTest data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
