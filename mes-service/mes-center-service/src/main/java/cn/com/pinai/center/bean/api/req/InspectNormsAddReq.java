package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "检验规格新增入参")
public class InspectNormsAddReq extends CommonRequest {

    @ApiModelProperty(value = "检验项编码")
    @NotBlank(message = "检验项编码不能为空")
    @NotNull
    private String inspectCode;

    @ApiModelProperty(value = "方法/仪器")
    @NotBlank(message = "方法/仪器不能为空")
    @NotNull
    private String method;

    @ApiModelProperty(value = "检验规格")
    @NotBlank(message = "检验规格不能为空")
    @NotNull
    private String norms;

    @ApiModelProperty(value = "所属料号")
    @NotBlank(message = "所属料号不能为空")
    private String materialCode;
}