package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.user.enums.PermissionTypeEnum;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class BasePermissionReq extends CommonRequest {

    @ApiModelProperty("权限名称")
    @NotBlank(message = "权限名称不能为空")
    private String name;

    @ApiModelProperty("权限类型")
    @NotBlank(message = "权限类型不能为空")
    private String type;

    @ApiModelProperty("权限父级编号")
    @NotBlank(message = "权限父级编号不能为空")
    private String parentId;

    @ApiModelProperty("权限编号")
    @NotBlank(message = "权限编号不能为空")
    private String identification;

    @ApiModelProperty("权限编号")
    private String path;

    @Override
    public void checkInput() {
        super.checkInput();
        PermissionTypeEnum typeEnum = PermissionTypeEnum.getEnumByType(this.getType());
        ParamHelper.nonNull(typeEnum, "非法的权限类型");
        String type = typeEnum.getType();
        if (type.equals(PermissionTypeEnum.BUTTON.getType()) || type.equals(PermissionTypeEnum.BUTTON.getType())) {
            ParamHelper.nonNull(this.path, "权限编号不能为空");
        }
    }
}
