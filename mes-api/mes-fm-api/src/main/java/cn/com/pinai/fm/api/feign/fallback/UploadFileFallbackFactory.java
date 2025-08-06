package cn.com.pinai.fm.api.feign.fallback;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.fm.api.feign.UploadFileFeign;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class UploadFileFallbackFactory implements FallbackFactory<UploadFileFeign> {
    @Override
    public UploadFileFeign create(Throwable cause) {
        return new UploadFileFeign() {
            @Override
            public Response persistentFile(String fileAddress) {
                return Response.fail(CommonResponseCode.SERVER_ERROR);
            }
        };
    }
}
