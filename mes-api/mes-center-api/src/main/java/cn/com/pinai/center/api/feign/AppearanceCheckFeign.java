package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.AppearanceCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.AppearanceCheckOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "AppearanceCheckFeign")
public interface AppearanceCheckFeign extends FmExportApi<AppearanceCheckOutput, AppearanceCheckPageQueryReq> {


}
