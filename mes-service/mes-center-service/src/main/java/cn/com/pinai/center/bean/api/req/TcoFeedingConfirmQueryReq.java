package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("TCO投料查询")
public class TcoFeedingConfirmQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "原材料批次号")
    private String materialCode;

    @ApiModelProperty(value = "投料人")
    private String createNickname;

    @ApiModelProperty(value = "投料日期区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "产线")
    private String productionLine;

    @ApiModelProperty(value = "确认状态：1. 已确认   2. 未确认")
    private Integer confirmStatus;

    @ApiModelProperty(value = "铜片类别")
    private String copperPlateModel;

}
