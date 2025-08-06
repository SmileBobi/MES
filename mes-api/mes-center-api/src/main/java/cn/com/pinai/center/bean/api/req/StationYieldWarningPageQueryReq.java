package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "工站良率预警")
public class StationYieldWarningPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "工站名称")
    private String stationName;

    @ApiModelProperty(value = "统计时间区间")
    private List<Date> statisticsTimeInterval;

}