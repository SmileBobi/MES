package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.ScanCodeReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScanCodeReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "ScanCodeReportFeign")
public interface ScanCodeReportFeign extends FmExportApi<ScanCodeReportOutput, ScanCodeReportPageQueryReq> {


}
