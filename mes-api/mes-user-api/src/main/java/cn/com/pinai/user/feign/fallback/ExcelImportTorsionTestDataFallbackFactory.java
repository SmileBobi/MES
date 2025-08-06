package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportPullTestData;
import cn.com.pinai.user.api.excel.ExcelImportTorsionTestData;
import cn.com.pinai.user.feign.ExcelImportTorsionTestDataFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportTorsionTestDataFallbackFactory implements FallbackFactory<ExcelImportTorsionTestDataFeign> {
    @Override
    public ExcelImportTorsionTestDataFeign create(Throwable cause) {
        return new ExcelImportTorsionTestDataFeign() {
            @Override
            public Response importSingleBatchData(BatchImportRequest<ExcelImportTorsionTestData> batchImportRequest) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
