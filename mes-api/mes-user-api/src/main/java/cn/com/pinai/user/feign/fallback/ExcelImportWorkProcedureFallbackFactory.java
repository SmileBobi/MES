package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportWorkProcedure;
import cn.com.pinai.user.feign.ExcelImportWorkProcedureFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportWorkProcedureFallbackFactory implements FallbackFactory<ExcelImportWorkProcedureFeign> {
    @Override
    public ExcelImportWorkProcedureFeign create(Throwable cause) {
        return new ExcelImportWorkProcedureFeign() {
            @Override
            public Response importSingleData(ExcelImportWorkProcedure data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
