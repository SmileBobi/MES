package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportFixedAsset;
import cn.com.pinai.user.feign.ExcelImportFixedAssetFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportFixedAssetFallbackFactory implements FallbackFactory<ExcelImportFixedAssetFeign> {
    @Override
    public ExcelImportFixedAssetFeign create(Throwable cause) {
        return new ExcelImportFixedAssetFeign() {
            @Override
            public Response importSingleData(ExcelImportFixedAsset data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
