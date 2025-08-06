package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "激光报工初始化")
public class InitLaserReportOutput extends CommonOutput {

    @ApiModelProperty(value = "订单工序详情ID")
    private Long id;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "计划生产数量")
    private Integer plannedQuantity;

    @ApiModelProperty(value = "报工数量")
    private Integer okQuantity;
}