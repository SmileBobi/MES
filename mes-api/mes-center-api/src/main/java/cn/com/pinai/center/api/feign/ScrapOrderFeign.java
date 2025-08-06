package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.ScrapOrderPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScrapOrderOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "ScrapOrderFeign")
public interface ScrapOrderFeign extends FmExportApi<ScrapOrderOutInfo, ScrapOrderPageQueryReq> {


}
