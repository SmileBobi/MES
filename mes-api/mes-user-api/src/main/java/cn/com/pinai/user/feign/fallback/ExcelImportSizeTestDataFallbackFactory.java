package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.feign.ExcelImportSizeTestDataFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportSizeTestDataFallbackFactory implements FallbackFactory<ExcelImportSizeTestDataFeign> {
    @Override
    public ExcelImportSizeTestDataFeign create(Throwable cause) {
        return new ExcelImportSizeTestDataFeign() {
            @Override
            public Response importSingleBatchData(BatchImportRequest<ExcelImportSizeTestData> batchImportRequest) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
