package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportSolderPadInspectionReport;
import cn.com.pinai.user.feign.ExcelImportSolderPadInspectionReportFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportSolderPadInspectionReportFallbackFactory implements FallbackFactory<ExcelImportSolderPadInspectionReportFeign> {
    @Override
    public ExcelImportSolderPadInspectionReportFeign create(Throwable cause) {
        return new ExcelImportSolderPadInspectionReportFeign() {
            @Override
            public Response importSingleData(ExcelImportSolderPadInspectionReport data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
