package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "编辑入参")
public class SerialNumberMarkingConfigEditReq extends CommonRequest {

    @ApiModelProperty(value = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @ApiModelProperty(value = "物料编码")
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "明码")
    @NotBlank(message = "明码不能为空")
    private String plainCode;

    @ApiModelProperty(value = "类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)")
    @NotBlank(message = "类别不能为空")
    private String category;

    @ApiModelProperty(value = "生产日期(类型有yyMMdd、yMMdd、ywwd)")
    @NotBlank(message = "生产日期不能为空")
    private String productTime;
}