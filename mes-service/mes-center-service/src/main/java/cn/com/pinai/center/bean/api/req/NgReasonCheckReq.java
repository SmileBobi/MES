package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class NgReasonCheckReq extends CommonRequest {

    @ApiModelProperty(value = "异常编号")
    @NotBlank(message = "异常编号不能为空")
    @NotNull(message = "异常编号不能为空")
    private String errorCode;
}
