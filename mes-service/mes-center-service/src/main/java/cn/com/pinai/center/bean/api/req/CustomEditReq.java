package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "客户表编辑入参")
public class CustomEditReq extends CommonRequest {

    private String id;

    @ApiModelProperty(value = "客户编码")
    private String customId;
}