package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.StationYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.StationYieldWarningOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "StationYieldWarningFeign")
public interface StationYieldWarningFeign extends FmExportApi<StationYieldWarningOutput, StationYieldWarningPageQueryReq> {


}
