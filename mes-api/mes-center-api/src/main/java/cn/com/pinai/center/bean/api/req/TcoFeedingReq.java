package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@Data
@ApiModel("TCO投料查询REQ")
public class TcoFeedingReq  {

    @ApiModelProperty(value = "原材料批次号")
    @NotBlank(message = "materialCode：原材料批次号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "成品料号")
    @NotBlank(message = "finishedProductMaterialCode：成品料号不能为空")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    @NotBlank(message = "shipmentItemNo：TCO料号不能为空")
    private String shipmentItemNo;

    @ApiModelProperty(value = "产线编号")
    @NotBlank(message = "productionLineId：产线编号不能为空")
    private String productionLineId;

    @ApiModelProperty(value = "投料总数")
    private Integer totalNum;

    @ApiModelProperty(value = "类别 OK-ok数量  NG-ng数量")
    private String type;
}
