package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.GaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "GaugeFeign")
public interface GaugeFeign extends FmExportApi<GaugeOutput, GaugePageQueryReq> {


}
