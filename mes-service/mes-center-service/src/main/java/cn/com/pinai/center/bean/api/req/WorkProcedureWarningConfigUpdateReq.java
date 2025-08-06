package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("编辑预警配置请求")
public class WorkProcedureWarningConfigUpdateReq {

    @ApiModelProperty(value = "配置ID")
    @NotNull(message = "配置ID不能为空")
    private Long id;

    @ApiModelProperty(value = "预警时间间隔")
    @NotBlank(message = "预警时间间隔不能为空")
    @NotNull
    private Integer warningTimeInterval;

    @ApiModelProperty(value = "预警数量下限")
    @NotBlank(message = "预警数量下限不能为空")
    @NotNull
    private Integer warningLowLimit;
}
