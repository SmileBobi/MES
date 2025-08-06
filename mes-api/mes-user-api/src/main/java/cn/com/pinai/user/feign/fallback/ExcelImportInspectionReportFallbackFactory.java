package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportInspectionReport;
import cn.com.pinai.user.feign.ExcelImportInspectionReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportInspectionReportFallbackFactory implements FallbackFactory<ExcelImportInspectionReportFeign> {
    @Override
    public ExcelImportInspectionReportFeign create(Throwable cause) {
        return new ExcelImportInspectionReportFeign() {
            @Override
            public Response importSingleData(ExcelImportInspectionReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
