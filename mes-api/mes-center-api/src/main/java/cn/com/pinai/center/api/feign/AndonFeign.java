package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "AndonFeign")
public interface AndonFeign extends FmExportApi<AndonOutput, AndonQueryReq> {


}
