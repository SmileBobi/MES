package cn.com.pinai.user.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@ApiModel(value = "角色授权权限")
public class AuthorizationPermissionReq {

    @ApiModelProperty(value = "角色编号")
    @NotBlank(message = "角色编号")
    private String roleId;

    @ApiModelProperty(value = "权限集合")
    @NotEmpty(message = "权限编号集不能为空")
    private List<String> permissions;
}
