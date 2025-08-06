package cn.com.pinai.user.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;
import cn.com.pinai.user.feign.ExcelImportTcoGaugeMachineFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ExcelImportTcoGaugeMachineFallbackFactory implements FallbackFactory<ExcelImportTcoGaugeMachineFeign> {
    @Override
    public ExcelImportTcoGaugeMachineFeign create(Throwable cause) {
        return new ExcelImportTcoGaugeMachineFeign() {
            @Override
            public Response importSingleData(ExcelImportTcoGaugeMachine data) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
