package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportLaserReport;
import cn.com.pinai.user.feign.ExcelImportLaserReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportLaserReportFallbackFactory implements FallbackFactory<ExcelImportLaserReportFeign> {
    @Override
    public ExcelImportLaserReportFeign create(Throwable cause) {
        return new ExcelImportLaserReportFeign() {
            @Override
            public Response importSingleData(ExcelImportLaserReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
