package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
@ApiModel(description = "目标产量表编辑入参")
public class TargetYieldEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Long id;


    @ApiModelProperty(value = "考勤日期")
    private LocalDate attendanceDate;


    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer status;


    @ApiModelProperty(value = "机种id")
    private String machineTypeId;


    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;


    @ApiModelProperty(value = "A-白班，B-夜班")
    private String shift;


    @ApiModelProperty(value = "目标产量")
    private Integer targetYield;
}