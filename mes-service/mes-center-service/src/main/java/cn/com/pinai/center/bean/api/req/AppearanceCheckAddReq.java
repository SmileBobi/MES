package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.CuDataEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
@ApiModel(description = "外形校验记录表新增入参")
public class AppearanceCheckAddReq extends CommonRequest {

    @ApiModelProperty(value = "订单ID")
    @NotBlank(message = "订单ID不能为空")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号")
    @NotBlank(message = "料号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "设备ID")
    @NotBlank(message = "设备ID不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "产线ID")
    private String productionLineId;

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    private String gaugeName;

    @ApiModelProperty(value = "贴膜周转标签1")
    @NotBlank(message = "贴膜周转标签不能为空")
    private String filmTurnoverLabel;

    @ApiModelProperty(value = "贴膜周转标签2")
    private String filmTurnoverLabel2;

    @ApiModelProperty(value = "贴膜周转标签3")
    private String filmTurnoverLabel3;

    @ApiModelProperty(value = "贴膜周转标签4")
    private String filmTurnoverLabel4;

    @ApiModelProperty(value = "cu数数据")
    private List<CuDataEntity> dataEntities;
}