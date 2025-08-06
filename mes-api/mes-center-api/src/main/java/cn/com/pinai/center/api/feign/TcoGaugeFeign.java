package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.TcoGaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "TcoGaugeFeign")
public interface TcoGaugeFeign extends FmExportApi<TcoGaugeOutput, TcoGaugePageQueryReq> {


}
