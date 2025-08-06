package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.FirstSampleReportQueryReq;
import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "FirstSampleReportFeign")
public interface FirstSampleReportFeign extends FmExportApi<FirstSampleReportOutInfo, FirstSampleReportQueryReq> {


}
