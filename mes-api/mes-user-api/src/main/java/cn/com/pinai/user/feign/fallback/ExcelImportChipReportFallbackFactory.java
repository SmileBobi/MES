package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportChipReport;
import cn.com.pinai.user.feign.ExcelImportChipReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportChipReportFallbackFactory implements FallbackFactory<ExcelImportChipReportFeign> {
    @Override
    public ExcelImportChipReportFeign create(Throwable cause) {
        return new ExcelImportChipReportFeign() {
            @Override
            public Response importSingleData(ExcelImportChipReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
