package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "焊接返工入参")
public class WeldReworkReq {

    @ApiModelProperty(value = "物料编码", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "替换点位", required = true)
    @NotBlank(message = "替换点位不能为空")
    private String replaceDot;

    @ApiModelProperty(value = "替换DC", required = true)
    @NotBlank(message = "替换DC不能为空")
    private String replaceDc;

    @ApiModelProperty(value = "产品序列号", required = true)
    @NotBlank(message = "产品序列号不能为空")
    private String materialProductionCode;
}
