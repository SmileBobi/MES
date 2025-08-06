package cn.com.pinai.user.api.req;

import cn.com.pinai.core.bean.req.QueryRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "用户查询入参")
public class UserQueryReq extends QueryRequest {

    @ApiModelProperty(value = "用户编码列表")
    private List<String> userIds;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notEmpty(userIds, "用户编码列表不能为空");
    }
}
