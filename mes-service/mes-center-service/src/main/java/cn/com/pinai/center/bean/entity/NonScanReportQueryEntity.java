package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/29 13:38
 */
@Data
public class NonScanReportQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String orderId;
    @Query(queryType = QueryType.LIKE)
    private String materialProductionCode;
    @Query(queryType = QueryType.LIKE)
    private String workProcedureName;
    private String gaugeCode;
    @Query(field = "report_time", queryType = QueryType.BETWEEN)
    private List<Date> reportTimeInterval;
    private String reportUser;
    private Date reportStartTime;
    private Date reportEndTime;

}
