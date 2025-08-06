package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "订单产品明细表")
public class ProductionOrderDetailOutput extends CommonOutput {

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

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

    @ApiModelProperty(value = "完成数量")
    private Integer accomplishQuantity;

    @ApiModelProperty(value = "NG数量")
    private Integer ngQuantity;

    @ApiModelProperty(value = "OK数量")
    private Integer okQuantity;

    private String parentOrderId;

    private Date certificateTime;

    private String closeStatus;

    private String materialName;

    private String workCenterName;

    private String unit;

    private String percent;

    @ApiModelProperty(value = "是否需要报工")
    private Boolean workReport;

    private String workReportNonScan;


}