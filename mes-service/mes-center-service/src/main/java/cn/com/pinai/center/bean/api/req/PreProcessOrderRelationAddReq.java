package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "前制程订单关联入参")
public class PreProcessOrderRelationAddReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Long id;


    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "前制程订单ID")
    private String preProcessOrderId;


    @ApiModelProperty(value = "cu1标签")
    private String cu1;


    @ApiModelProperty(value = "cu2标签")
    private String cu2;


    @ApiModelProperty(value = "cu3标签")
    private String cu3;


    @ApiModelProperty(value = "cu4标签")
    private String cu4;


    @ApiModelProperty(value = "cu5标签")
    private String cu5;


    @ApiModelProperty(value = "cu6标签")
    private String cu6;


    @ApiModelProperty(value = "cu7标签")
    private String cu7;


}