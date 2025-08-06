package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "热压信息新增参数")
public class HotPressingAddReq extends CommonRequest {

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "订单编号不能为空")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "操作人", required = true)
    @NotBlank(message = "操作人不能为空")
    private String createUser;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "产线", required = true)
    @NotBlank(message = "产线不能为空")
    private String productionLine;

    @ApiModelProperty(value = "治具编码", required = true)
    @NotBlank(message = "治具编码不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "贴膜周转标签", required = true)
    @NotBlank(message = "贴膜周转标签不能为空")
    private String filmApplicationLabel;

}
