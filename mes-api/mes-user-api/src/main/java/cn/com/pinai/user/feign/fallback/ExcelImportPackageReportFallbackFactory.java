package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportPackageReport;
import cn.com.pinai.user.feign.ExcelImportPackageReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportPackageReportFallbackFactory implements FallbackFactory<ExcelImportPackageReportFeign> {
    @Override
    public ExcelImportPackageReportFeign create(Throwable cause) {
        return new ExcelImportPackageReportFeign() {
            @Override
            public Response importSingleData(ExcelImportPackageReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
