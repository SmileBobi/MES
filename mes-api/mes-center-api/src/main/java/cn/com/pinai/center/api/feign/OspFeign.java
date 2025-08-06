package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.OspPageQueryReq;
import cn.com.pinai.center.bean.api.resp.OspOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "OspFeign")
public interface OspFeign extends FmExportApi<OspOutput, OspPageQueryReq> {


}
