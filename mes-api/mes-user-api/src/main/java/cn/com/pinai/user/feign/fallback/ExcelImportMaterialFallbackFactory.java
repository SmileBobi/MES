package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.feign.ExcelImportMaterialFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportMaterialFallbackFactory implements FallbackFactory<ExcelImportMaterialFeign> {
    @Override
    public ExcelImportMaterialFeign create(Throwable cause) {
        return new ExcelImportMaterialFeign() {
            @Override
            public Response importSingleData(ExcelImportMaterial data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
