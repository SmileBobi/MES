package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(value = "授权设备登录登录")
public class AuthEquimpentReq extends CommonRequest {

    @ApiModelProperty(value = "手机号", required = true)
    private String identification;

    @ApiModelProperty(value = "认证信息【密码】", required = true)
    private String password;

    @ApiModelProperty(value = "产线用户选择设备编号", required = true)
    private String equipmentId;

    @ApiModelProperty(value = "产线用户选择设备编号", required = true)
    private String jigCode;
}
