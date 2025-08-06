package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportWeldReport;
import cn.com.pinai.user.feign.ExcelImportWeldReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportWeldReportFallbackFactory implements FallbackFactory<ExcelImportWeldReportFeign> {
    @Override
    public ExcelImportWeldReportFeign create(Throwable cause) {
        return new ExcelImportWeldReportFeign() {
            @Override
            public Response importSingleData(ExcelImportWeldReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
