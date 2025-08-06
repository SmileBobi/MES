package cn.com.pinai.user.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("新增用户请求")
public class UserAddReq extends BaseUserReq {

    //@ApiModelProperty(value = "用户密码")
    //@NotBlank(message = "密码不能为空")
    //private String password;

}
