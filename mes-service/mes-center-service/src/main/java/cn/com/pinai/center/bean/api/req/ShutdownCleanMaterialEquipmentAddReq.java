package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.constant.YesOrNotEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("设备停机状态表")
public class ShutdownCleanMaterialEquipmentAddReq extends CommonRequest {

    @ApiModelProperty(value = "设备id")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "停机开始时间")
    private Date startTime;

    @ApiModelProperty(value = "停机结束时间")
    private Date endTime;

    @ApiModelProperty(value = "停机状态（1：是，0：否）")
    private String status = YesOrNotEnum.YES.getStatus();
}
