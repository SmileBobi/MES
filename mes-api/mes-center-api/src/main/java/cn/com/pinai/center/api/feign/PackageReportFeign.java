package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialProduceReportOutput;
import cn.com.pinai.center.bean.api.resp.PackageReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "PackageReportFeign")
public interface PackageReportFeign extends FmExportApi<PackageReportOutInfo, MaterialProduceReportPageQueryReq> {


}
