package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("TCO投料结转")
public class TcoFeedingAdForwardReq extends CommonRequest {

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty("产线编号")
    private String productionLineId;

    @ApiModelProperty(value = "产线")
    private String productionLine;

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "结转数量")
    private Integer forwardCount;

    @ApiModelProperty(value = "原投料记录的id")
    private Integer feedingId;

}
