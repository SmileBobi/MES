package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/29 14:56
 */
@Data
public class NonScanReportReq extends PageQueryRequest {

    private String orderId;
    private String materialProductionCode;
    private String workProcedureName;
    private String gaugeCode;
    private List<Date> reportTimeInterval;
    private String reportUser;
    private Date reportStartTime;
    private Date reportEndTime;

}
