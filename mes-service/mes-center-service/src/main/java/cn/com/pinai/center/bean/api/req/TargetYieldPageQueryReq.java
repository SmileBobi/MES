package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "目标产量表分页查询入参")
public class TargetYieldPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "单据编码")
    private String yieldId;


    @ApiModelProperty(value = "考勤日期")
    private List<LocalDate> attendanceDateInterval;


    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;


    @ApiModelProperty(value = "A-白班，B-夜班")
    private String shift;


    @ApiModelProperty(value = "创建人")
    private String createUser;


    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;


}