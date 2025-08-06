package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.constant.UserResponseCode;
import cn.com.pinai.user.enums.LoginTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "登录用户请求参数")
public class AuthUserReq extends CommonRequest {

    @ApiModelProperty(value = "用户标识【手机号、工号、用户名等等】", required = true)
    @NotBlank(message = "用户标识不能为空")
    private String identification;

    @ApiModelProperty(value = "认证信息【密码】", required = true)
    @NotBlank(message = "密码不能为空")
    private String password;

    @ApiModelProperty("登录类型")
    @NotBlank(message = "登录类型不能为空")
    private String type;

    @ApiModelProperty("产线用户选择设备编号")
    private String equipmentId;

    @Override
    public void checkInput() {
        super.checkInput();
        LoginTypeEnum typeEnum = LoginTypeEnum.getEnumByType(this.type);
        Assert.notNull(typeEnum, UserResponseCode.LOGIN_TYPE_ERROR, this.type);
        if (typeEnum.getType().equals(LoginTypeEnum.PRODUCT_LINE.getType())) {
            Assert.notNull(this.equipmentId, UserResponseCode.LOGIN_EQUIPMENT_ID_IS_NULL);
        }
    }
}
