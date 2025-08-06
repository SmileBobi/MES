package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("校验请求")
public class CheckReq {

    @ApiModelProperty(value = "校验类型： 1001-设备校验")
    @NotBlank(message = "校验类型不能为空")
    @NotNull
    private String type;

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    @NotNull
    private String code;
}
