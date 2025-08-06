package cn.com.pinai.user.api.req;

import cn.com.pinai.core.bean.req.QueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "用户昵称查询入参")
public class UserQueryListReq extends QueryRequest {

    @ApiModelProperty(value = "用户昵称")
    private String nickname;
}
