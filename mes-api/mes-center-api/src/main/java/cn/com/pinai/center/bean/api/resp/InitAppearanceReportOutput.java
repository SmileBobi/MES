package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "外观总检报工初始化返参")
public class InitAppearanceReportOutput extends CommonOutput {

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