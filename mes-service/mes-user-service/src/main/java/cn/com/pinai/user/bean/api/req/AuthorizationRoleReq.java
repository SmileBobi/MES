package cn.com.pinai.user.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@ApiModel(value = "用户授权角色")
public class AuthorizationRoleReq {

    @ApiModelProperty(value = "用户编号")
    @NotBlank(message = "用户编号")
    private String userId;

    @ApiModelProperty(value = "角色编号集合")
    @NotEmpty(message = "角色编号集不能为空")
    private List<String> roles;
}
