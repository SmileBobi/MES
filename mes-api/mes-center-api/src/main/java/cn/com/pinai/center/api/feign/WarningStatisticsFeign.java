package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.GaugeReportRecordPageQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeReportRecordOutput;
import cn.com.pinai.center.bean.api.resp.WorkProcedureWarningStatisticsOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "WarningStatisticsFeign")
public interface WarningStatisticsFeign extends FmExportApi<WorkProcedureWarningStatisticsOutput, WorkProcedureWarningStatisticsPageQueryReq> {


}
