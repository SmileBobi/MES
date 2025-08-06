package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "新增入参")
public class MaterialModelComparisonEditReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码")
    @NotBlank(message = "物料编码不能为空")
    @NotNull(message = "物料编码不能为空")
    private String code;

    @ApiModelProperty(value = "物料名称")
    private String name;

    @ApiModelProperty(value = "TCO型号")
    @NotNull(message = "TCO型号不能为空")
    private String model;

    @ApiModelProperty(value = "条码长度限制")
    private Integer length;

    @ApiModelProperty(value = "单据状态：1. 已审核   2. 未审核")
    private Integer billState;

}