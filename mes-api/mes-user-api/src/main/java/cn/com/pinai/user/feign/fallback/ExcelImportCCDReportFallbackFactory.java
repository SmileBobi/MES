package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportCCDReport;
import cn.com.pinai.user.feign.ExcelImportCCDReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportCCDReportFallbackFactory implements FallbackFactory<ExcelImportCCDReportFeign> {
    @Override
    public ExcelImportCCDReportFeign create(Throwable cause) {
        return new ExcelImportCCDReportFeign() {
            @Override
            public Response importSingleData(ExcelImportCCDReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
