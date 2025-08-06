package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("编辑预警邮箱请求")
public class WorkProcedureWarningEmailUpdateReq {
    @ApiModelProperty(value = "")
    private Long id;

    @ApiModelProperty(value = "被通知人姓名")
    @NotBlank(message = "被通知人姓名不能为空")
    @NotNull
    private String emailUser;

    @ApiModelProperty(value = "邮箱")
    @NotBlank(message = "邮箱不能为空")
    @NotNull
    private String email;

    @ApiModelProperty(value = "通知类型 1-预警 2-工时")
    @NotBlank(message = "通知类型不能为空")
    private String type;
}
