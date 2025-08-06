package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "订单产品明细表")
public class ProductionOrderDetailAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;


    @ApiModelProperty(value = "订单ID")
    private String orderId;


    @ApiModelProperty(value = "工序编码")
    private String procedureCode;


    @ApiModelProperty(value = "工序名称")
    private String procedureName;


    @ApiModelProperty(value = "计划数量")
    private Integer plannedQuantity;


    @ApiModelProperty(value = "OK数量")
    private Integer ngQuantity;


    @ApiModelProperty(value = "NG数量")
    private Integer okQuantity;
}