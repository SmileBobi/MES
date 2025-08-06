package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;


@Data
@ApiModel("工序预警信息查询入参")
public class WorkProcedureWarningStatisticsPageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "工序名称")
    private String name;

    @ApiModelProperty(value = "机种名称")
    private String machineName;

    @ApiModelProperty(value = "是否预警")
    private Integer isWarning;

    @ApiModelProperty(value = "取值时间区间")
    private List<Date> createTimeInterval;
    
}
