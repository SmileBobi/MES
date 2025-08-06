package cn.com.pinai.user.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "权限添加")
public class PermissionEditReq extends BasePermissionReq {

    @ApiModelProperty("权限编号")
    @NotBlank
    private String permissionId;

}
