package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.BlisterBoxReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.BlisterBoxReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "BlisterBoxReportFeign")
public interface BlisterBoxReportFeign extends FmExportApi<BlisterBoxReportOutput, BlisterBoxReportPageQueryReq> {


}
