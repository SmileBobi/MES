package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "角色修改")
public class RoleEditReq extends BaseRoleReq {

    @ApiModelProperty("角色编号")
    @NotBlank(message = "角色编号不能为空")
    private String roleId;

}
