package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "工艺路线工序设备编辑入参")
public class PrWpEquipmentEditReq extends CommonRequest {

    @ApiModelProperty(value = "设备code")
    private String equipmentId;

}