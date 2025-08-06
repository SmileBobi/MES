package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.api.excel.ExcelImportPreProcessOrderRelation;
import cn.com.pinai.user.feign.ExcelImportMaterialFeign;
import cn.com.pinai.user.feign.ExcelImportPreProcessOrderRelationFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportPreProcessOrderRelationFallbackFactory implements FallbackFactory<ExcelImportPreProcessOrderRelationFeign> {
    @Override
    public ExcelImportPreProcessOrderRelationFeign create(Throwable cause) {
        return new ExcelImportPreProcessOrderRelationFeign() {
            @Override
            public Response importSingleData(ExcelImportPreProcessOrderRelation data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
