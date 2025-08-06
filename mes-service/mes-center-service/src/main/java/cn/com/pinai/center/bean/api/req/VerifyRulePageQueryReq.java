package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "序列号编码规则表分页查询入参")
public class VerifyRulePageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "料号")
    private String type;


    @ApiModelProperty(value = "标记")
    private String flag;
}