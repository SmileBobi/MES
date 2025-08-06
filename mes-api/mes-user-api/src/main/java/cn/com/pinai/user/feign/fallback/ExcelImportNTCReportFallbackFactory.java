package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportNTCReport;
import cn.com.pinai.user.feign.ExcelImportNTCReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportNTCReportFallbackFactory implements FallbackFactory<ExcelImportNTCReportFeign> {
    @Override
    public ExcelImportNTCReportFeign create(Throwable cause) {
        return new ExcelImportNTCReportFeign() {
            @Override
            public Response importSingleData(ExcelImportNTCReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
