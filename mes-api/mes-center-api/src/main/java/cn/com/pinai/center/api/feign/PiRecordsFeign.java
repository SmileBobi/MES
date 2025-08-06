package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.PiRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PiRecordsOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "PiRecordsFeign")
public interface PiRecordsFeign extends FmExportApi<PiRecordsOutInfo, PiRecordsPageQueryReq> {


}
