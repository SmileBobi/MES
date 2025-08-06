package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportResistanceReport;
import cn.com.pinai.user.feign.ExcelImportResistanceReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportResistanceReportFallbackFactory implements FallbackFactory<ExcelImportResistanceReportFeign> {

    @Override
    public ExcelImportResistanceReportFeign create(Throwable cause) {
        return new ExcelImportResistanceReportFeign() {
            @Override
            public Response importSingleData(ExcelImportResistanceReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
