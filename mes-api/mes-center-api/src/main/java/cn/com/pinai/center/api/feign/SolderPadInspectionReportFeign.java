package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SolderPadInspectionReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "SolderPadInspectionReportFeign")
public interface SolderPadInspectionReportFeign extends FmExportApi<SolderPadInspectionReportOutput, MaterialProduceReportPageQueryReq> {


}
