package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.CodeRepaintPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CodeRepaintOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "CodeRepaintFeign")
public interface CodeRepaintFeign extends FmExportApi<CodeRepaintOutInfo, CodeRepaintPageQueryReq> {


}
