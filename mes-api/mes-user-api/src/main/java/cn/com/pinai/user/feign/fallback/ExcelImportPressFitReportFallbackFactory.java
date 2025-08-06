package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportPressFitReport;
import cn.com.pinai.user.feign.ExcelImportPressFitReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportPressFitReportFallbackFactory implements FallbackFactory<ExcelImportPressFitReportFeign> {
    @Override
    public ExcelImportPressFitReportFeign create(Throwable cause) {
        return new ExcelImportPressFitReportFeign() {
            @Override
            public Response importSingleData(ExcelImportPressFitReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
