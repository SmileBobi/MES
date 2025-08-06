package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportMaterialBill;
import cn.com.pinai.user.feign.ExcelImportMaterialBillFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportMaterialBillFallbackFactory implements FallbackFactory<ExcelImportMaterialBillFeign> {
    @Override
    public ExcelImportMaterialBillFeign create(Throwable cause) {
        return new ExcelImportMaterialBillFeign() {
            @Override
            public Response importSingleData(ExcelImportMaterialBill data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
