package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportAppearanceReport;
import cn.com.pinai.user.feign.ExcelImportAppearanceReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportAppearanceReportFallbackFactory implements FallbackFactory<ExcelImportAppearanceReportFeign> {
    @Override
    public ExcelImportAppearanceReportFeign create(Throwable cause) {
        return new ExcelImportAppearanceReportFeign() {
            @Override
            public Response importSingleData(ExcelImportAppearanceReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
