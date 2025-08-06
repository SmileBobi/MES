package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class MaterialErrorInfoReq {

    @ApiModelProperty(value = "序列号", required = true)
    @NotBlank(message = "序列号不能为空")
    private String materialProductionCode;

    @ApiModelProperty(value = "异常编号", required = true)
    @NotBlank(message = "异常编号不能为空")
    private String errorCode;

}
