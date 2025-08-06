package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.PunchShapePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PunchShapeOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "PunchShapeFeign")
public interface PunchShapeFeign extends FmExportApi<PunchShapeOutput, PunchShapePageQueryReq> {


}
