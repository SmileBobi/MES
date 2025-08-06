package cn.com.pinai.user.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
@ApiModel("修改用户请求")
public class UserEditReq extends BaseUserReq {

    @ApiModelProperty(value = "用户工号")
    @NotBlank(message = "用户工号不能为空")
    private String userId;
}
