package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.HotPressingPageQueryReq;
import cn.com.pinai.center.bean.api.resp.HotPressingOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "HotPressingFeign")
public interface HotPressingFeign extends FmExportApi<HotPressingOutput, HotPressingPageQueryReq> {


}
