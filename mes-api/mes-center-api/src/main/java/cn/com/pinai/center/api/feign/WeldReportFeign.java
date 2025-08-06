package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageReportOutInfo;
import cn.com.pinai.center.bean.api.resp.WeldReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "WeldReportFeign")
public interface WeldReportFeign extends FmExportApi<WeldReportOutInfo, MaterialProduceReportPageQueryReq> {


}
