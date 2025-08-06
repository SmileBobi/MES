package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "PreProcessOrderRelationFeign")
public interface PreProcessOrderRelationFeign extends FmExportApi<PreProcessOrderRelationOutput, PreProcessOrderRelationPageQueryReq> {


}
