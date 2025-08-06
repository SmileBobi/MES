package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.SerialNumberRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberRuleOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "SerialNumberRuleFeign")
public interface SerialNumberRuleFeign extends FmExportApi<SerialNumberRuleOutput, SerialNumberRulePageQueryReq> {


}
