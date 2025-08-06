package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "外形校验记录表编辑入参")
public class AppearanceCheckEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "订单ID")
    private String orderId;


    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;


    @ApiModelProperty(value = "设备ID")
    private String equipmentId;


    @ApiModelProperty(value = "设备名称")
    private String equipmentName;


    @ApiModelProperty(value = "产线ID")
    private String productionLineId;


    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;


    @ApiModelProperty(value = "治具名称")
    private String gaugeName;


    @ApiModelProperty(value = "班次：白，夜")
    private String shift;


    @ApiModelProperty(value = "贴膜周转标签1")
    private String filmTurnoverLabel;

    @ApiModelProperty(value = "贴膜周转标签2")
    private String filmTurnoverLabel2;

    @ApiModelProperty(value = "贴膜周转标签3")
    private String filmTurnoverLabel3;

    @ApiModelProperty(value = "贴膜周转标签4")
    private String filmTurnoverLabel4;

    @ApiModelProperty(value = "周转标签")
    private String turnoverLabel;

    @ApiModelProperty(value = "周转数量")
    private Integer turnoverNum;

    @ApiModelProperty(value = "使用数量")
    private Integer useNum;

    @ApiModelProperty(value = "cu")
    private Integer cu;
}