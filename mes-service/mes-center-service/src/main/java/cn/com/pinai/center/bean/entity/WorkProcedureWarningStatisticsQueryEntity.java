package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class WorkProcedureWarningStatisticsQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.EQ)
    private String code;

    @Query(queryType = QueryType.EQ)
    private String machineCode;

    @Query(queryType = QueryType.LIKE)
    private String machineName;

    @Query(queryType = QueryType.EQ)
    private Integer isWarning;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
