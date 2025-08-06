package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportPullTestData;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.feign.ExcelImportPullTestDataFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportPullTestDataFallbackFactory implements FallbackFactory<ExcelImportPullTestDataFeign> {
    @Override
    public ExcelImportPullTestDataFeign create(Throwable cause) {
        return new ExcelImportPullTestDataFeign() {
            @Override
            public Response importSingleBatchData(BatchImportRequest<ExcelImportPullTestData> batchImportRequest) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
