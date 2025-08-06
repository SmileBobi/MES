package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/29 15:06
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "NonScanReportFeign")
public interface NonScanReportFeign extends FmExportApi<NonScanReportOutput, NonScanReportReq> {
}
