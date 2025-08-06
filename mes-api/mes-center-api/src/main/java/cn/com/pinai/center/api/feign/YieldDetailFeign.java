package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.YieldDetailReq;
import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "YieldDetailFeign")
public interface YieldDetailFeign extends FmExportApi<YieldDetailOutput, YieldDetailReq> {
}
