package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportCustom;
import cn.com.pinai.user.feign.ExcelImportCustomFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportCustomFallbackFactory implements FallbackFactory<ExcelImportCustomFeign> {
    @Override
    public ExcelImportCustomFeign create(Throwable cause) {
        return new ExcelImportCustomFeign() {
            @Override
            public Response importSingleData(ExcelImportCustom data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
