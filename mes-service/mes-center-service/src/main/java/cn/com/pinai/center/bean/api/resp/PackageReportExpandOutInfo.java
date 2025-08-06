package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel(description = "包装报工拓展箱号信息")
public class PackageReportExpandOutInfo implements Serializable {

    /**
     * 物料产品编码 / 产品序列号
     */
    @ApiModelProperty(value = "物料产品编码")
    private String materialProductionCode;

    /**
     * 物料编码 / 料号
     */
    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "箱号")
    private String packageCode;

    /**
     * 完成的数量
     */
    @ApiModelProperty(value = "完成数量")
    private Integer accomplishQuantity;

    /**
     * 箱子容量
     */
    @ApiModelProperty(value = "箱子容量")
    private Integer packageCapacity;
}