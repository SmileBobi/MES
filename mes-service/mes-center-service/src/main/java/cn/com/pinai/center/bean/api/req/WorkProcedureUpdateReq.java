package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("编辑工序请求")
public class WorkProcedureUpdateReq {

    @ApiModelProperty(value = "工序ID")
    @NotNull(message = "工序ID不能为空")
    private Long id;

    @ApiModelProperty(value = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    @NotNull
    private String name;

    @ApiModelProperty(value = "预警工序：1. 是   2. 否")
    private Integer warningProcedure;

    @ApiModelProperty(value = "良率下限")
    private Double lowLimit;

    @ApiModelProperty(value = "是否计算复判:1. 是   2. 否")
    private Integer calculateReJudgment;
}
