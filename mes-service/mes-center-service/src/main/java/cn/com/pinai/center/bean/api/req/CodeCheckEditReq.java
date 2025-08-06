package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "喷码校验表编辑入参")
public class CodeCheckEditReq extends CommonRequest {

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "喷码开头校验内容")
    private String checkContent;


}