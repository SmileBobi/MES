package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(description = "检验规格查询入参")
public class InspectNormsQueryReq extends CommonRequest {

    @ApiModelProperty(value = "检验项编码")
    @NotBlank(message = "检验项编码不能为空")
    private String inspectCode;

    @ApiModelProperty(value = "所属料号")
    @NotBlank(message = "所属料号不能为空")
    private String materialCode;
}