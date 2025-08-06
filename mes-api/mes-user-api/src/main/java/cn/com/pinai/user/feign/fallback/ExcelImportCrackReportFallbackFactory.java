package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportCrackReport;
import cn.com.pinai.user.feign.ExcelImportCrackReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportCrackReportFallbackFactory implements FallbackFactory<ExcelImportCrackReportFeign> {
    @Override
    public ExcelImportCrackReportFeign create(Throwable cause) {
        return new ExcelImportCrackReportFeign() {
            @Override
            public Response importSingleData(ExcelImportCrackReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
