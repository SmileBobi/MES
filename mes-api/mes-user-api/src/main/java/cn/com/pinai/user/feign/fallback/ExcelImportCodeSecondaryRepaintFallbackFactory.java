package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import cn.com.pinai.user.api.excel.ExcelImportCodeSecondaryRepaint;
import cn.com.pinai.user.feign.ExcelImportCodeRepaintFeign;
import cn.com.pinai.user.feign.ExcelImportCodeSecondaryRepaintFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportCodeSecondaryRepaintFallbackFactory implements FallbackFactory<ExcelImportCodeSecondaryRepaintFeign> {
    @Override
    public ExcelImportCodeSecondaryRepaintFeign create(Throwable cause) {
        return new ExcelImportCodeSecondaryRepaintFeign() {
            @Override
            public Response importSingleData(ExcelImportCodeSecondaryRepaint data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
