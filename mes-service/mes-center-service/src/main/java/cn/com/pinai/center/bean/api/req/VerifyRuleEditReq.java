package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "序列号编码规则表编辑入参")
public class VerifyRuleEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "料号")
    private String type;


    @ApiModelProperty(value = "标记")
    private String flag;


    @ApiModelProperty(value = "索引")
    private Integer subscript;


}