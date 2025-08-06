package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
@ApiModel("TCO标签")
public class UpdateLabelPrintReq extends BaseWorkshopReq {

    @ApiModelProperty("料号")
    @NotBlank(message = "料号不能为空")
    private String materialCode;

    @ApiModelProperty("本箱数量")
    @NotBlank(message = "本箱数量不能为空")
    private Integer count;

    @ApiModelProperty(value = "全检")
    @NotBlank(message = "全检不能为空")
    private String fullInspection;

    @ApiModelProperty(value = "目检")
    @NotBlank(message = "目检不能为空")
    private String visualInspection;

    @ApiModelProperty(value = "线别")
    @NotBlank(message = "线别不能为空")
    private String lineType;

    @ApiModelProperty(value = "本箱数量")
    @NotBlank(message = "本箱数量不能为空")
    private String classes;

    @ApiModelProperty(value = "GNG")
    @NotBlank(message = "GNG不能为空")
    private String gng;

    @ApiModelProperty(value = "投料时间")
    private Date feedingTime;

    @ApiModelProperty(value = "投料总数量")
    private Integer feedingCount;
}
