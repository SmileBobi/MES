package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.LaserReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "LaserReportFeign")
public interface LaserReportFeign extends FmExportApi<LaserReportOutput, MaterialProduceReportPageQueryReq> {


}
