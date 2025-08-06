package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "前制程追溯查询入参")
public class PreProcessTraceabilityQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "产品序列号")
    @NotBlank(message = "产品序列号不能为空")
    @NotNull(message = "产品序列号不能为空")
    private String materialProductionCode;

}