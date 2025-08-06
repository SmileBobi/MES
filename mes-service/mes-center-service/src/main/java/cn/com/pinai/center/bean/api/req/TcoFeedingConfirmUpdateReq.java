package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel("TCO投料")
public class TcoFeedingConfirmUpdateReq {

    @ApiModelProperty("id")
    @NotNull(message = "id不能为空")
    private Integer id;

    @ApiModelProperty("原材料批次号")
    @NotBlank(message = "原材料批次号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "产线")
    private String productionLine;

    @ApiModelProperty(value = "班次")
    private String classes;

    @ApiModelProperty(value = "领料数")
    private Integer count;

    @ApiModelProperty(value = "投料时间")
    private Date createTime;

    @ApiModelProperty(value = "铜片类别")
    private String copperPlateModel;

    @ApiModelProperty(value = "已打印数量")
    private Integer printedQuantity;

    @ApiModelProperty(value = "已消耗数量")
    private Integer deductionOfRemainingQuantity;

    @ApiModelProperty(value = "投料id")
    private Integer feedingId;

    @ApiModelProperty("产线编号")
    private String productionLineId;
}
