package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "激光焊接报工信息分页查询")
public class LasterWeldingReportPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "单据编号")
    private String reportId;

    @ApiModelProperty(value = "订单编码")
    private String orderId;

    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "订单数量")
    private Integer orderQuantity;

    @ApiModelProperty(value = "过站数量")
    private Integer overStationQuantity;

    @ApiModelProperty(value = "产线")
    private Integer productionLine;

    @ApiModelProperty(value = "机种")
    private Integer machineType;

    @ApiModelProperty(value = "操作人员")
    private Integer createUser;

    @ApiModelProperty(value = "报工设备")
    private Integer reportEquipment;

    @ApiModelProperty(value = "治具编号")
    private Integer extraInfo;

    @ApiModelProperty(value = "产品序列号1")
    private Integer productionCodeOne;

    @ApiModelProperty(value = "产品序列号2")
    private Integer productionCodeTwo;

}
