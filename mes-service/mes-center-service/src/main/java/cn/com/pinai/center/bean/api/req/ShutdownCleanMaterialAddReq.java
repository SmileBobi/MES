package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("停机清料")
public class ShutdownCleanMaterialAddReq extends CommonRequest {

    @ApiModelProperty(value = "产线id")
    private String productionLineId;

    @ApiModelProperty(value = "产线名称")
    private String productionLineName;

    @ApiModelProperty(value = "设备id")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "停机时长（min）")
    private Integer shutdownDuration;

}
