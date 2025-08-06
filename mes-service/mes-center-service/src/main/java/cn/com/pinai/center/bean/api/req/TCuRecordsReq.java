package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TCuRecordsReq {

    @ApiModelProperty(name = "orderId" , value = "订单ID")
    private String orderId;

    @ApiModelProperty(name = "rawMaterialBatch" , value = "原料批次")
    private String rawMaterialBatch;

    @ApiModelProperty(name = "rawMaterialCode" , value = "原料料号")
    private String rawMaterialCode;

    @ApiModelProperty(name = "rawMaterialNumber" , value = "原料数量")
    private Double rawMaterialNumber;

    @ApiModelProperty(name = "num" , value = "查询数量")
    private int num;
}
