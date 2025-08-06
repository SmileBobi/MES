package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.TcoFeedingConfirmQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingConfirmOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "FeedingConfirmFeign")
public interface FeedingConfirmFeign extends FmExportApi<TcoFeedingConfirmOutInfo, TcoFeedingConfirmQueryReq> {


}
