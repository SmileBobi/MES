package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import cn.com.pinai.user.feign.ExcelImportCodeRepaintFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportCodeRepaintFallbackFactory implements FallbackFactory<ExcelImportCodeRepaintFeign> {
    @Override
    public ExcelImportCodeRepaintFeign create(Throwable cause) {
        return new ExcelImportCodeRepaintFeign() {
            @Override
            public Response importSingleData(ExcelImportCodeRepaint data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
