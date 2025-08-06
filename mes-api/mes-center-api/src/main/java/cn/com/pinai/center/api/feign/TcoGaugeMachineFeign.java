package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.TcoGaugeMachinePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeMachineOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "TcoGaugeMachineFeign")
public interface TcoGaugeMachineFeign extends FmExportApi<TcoGaugeMachineOutInfo, TcoGaugeMachinePageQueryReq> {


}
