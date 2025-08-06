package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportBlisterBoxReport;
import cn.com.pinai.user.feign.ExcelImportBlisterBoxReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportBlisterBoxReportFallbackFactory implements FallbackFactory<ExcelImportBlisterBoxReportFeign> {
    @Override
    public ExcelImportBlisterBoxReportFeign create(Throwable cause) {
        return new ExcelImportBlisterBoxReportFeign() {
            @Override
            public Response importSingleData(ExcelImportBlisterBoxReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
