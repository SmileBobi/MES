package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportProductionLineOrder;
import cn.com.pinai.user.feign.ExcelImportProductionLineFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportProductionLineFallbackFactory implements FallbackFactory<ExcelImportProductionLineFeign> {
    @Override
    public ExcelImportProductionLineFeign create(Throwable cause) {
        return new ExcelImportProductionLineFeign() {
            @Override
            public Response importSingleData(ExcelImportProductionLineOrder data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
