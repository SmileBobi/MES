package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(description = "治具审核入参")
public class GaugeReviewReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @NotBlank(message = "治具名称不能为空")
    @NotNull(message = "治具名称不能为空")
    private String gaugeName;

    @ApiModelProperty(value = "审核类别【1-制造审核;2-品质审核;3-生计/工程审核】")
    private String reviewType;

    @ApiModelProperty(value = "审核状态：1已审核、0未审核")
    private Integer reviewStatus = 0;

}