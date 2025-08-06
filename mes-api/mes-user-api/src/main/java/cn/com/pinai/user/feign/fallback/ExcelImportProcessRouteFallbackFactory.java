package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportProcessRoute;
import cn.com.pinai.user.feign.ExcelImportProcessRouteFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExcelImportProcessRouteFallbackFactory implements FallbackFactory<ExcelImportProcessRouteFeign> {
    @Override
    public ExcelImportProcessRouteFeign create(Throwable cause) {
        return new ExcelImportProcessRouteFeign() {
            @Override
            public Response importSingleBatchData(BatchImportRequest<ExcelImportProcessRoute> batchImportRequest) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
