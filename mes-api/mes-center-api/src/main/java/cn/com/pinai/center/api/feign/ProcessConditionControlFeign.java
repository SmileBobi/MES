package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlRecordsOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "ProcessConditionControlFeign")
public interface ProcessConditionControlFeign extends FmExportApi<ProcessConditionControlRecordsOutInfo, ProcessConditionControlRecordsPageQueryReq> {


}
