package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.TcoFeedingQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "FeedingFeign")
public interface FeedingFeign extends FmExportApi<TcoFeedingOutInfo, TcoFeedingQueryReq> {


}
