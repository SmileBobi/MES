package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "机种每日出勤表分页查询入参")
public class ModelsAttendancePageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "考勤日期区间")
    private List<LocalDate> attendanceDateInterval;


    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;


    @ApiModelProperty(value = "班次【A、B】")
    private String shift;

    @ApiModelProperty(value = "创建开始时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人名称")
    private String createUsername;

}