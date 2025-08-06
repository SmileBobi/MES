package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
@ApiModel(description = "目标产量表返回参数")
public class TargetYieldOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "单据编码")
    private String yieldId;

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

    @ApiModelProperty(value = "审核用户")
    private String checkUser;

    @ApiModelProperty(value = "审核时间")
    private Date checkTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

}