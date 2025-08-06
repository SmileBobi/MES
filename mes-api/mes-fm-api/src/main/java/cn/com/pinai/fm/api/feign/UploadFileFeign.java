package cn.com.pinai.fm.api.feign;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = FeignNameConstants.FM, contextId = "UploadFileFeign")
public interface UploadFileFeign {

    @LogAnnotation
    @ApiOperation(value = "持久化文件")
    @PostMapping(value = "fm/persistent")
    Response persistentFile(@RequestParam("fileAddress") String fileAddress);

}
