package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "设备宕机次数编辑入参")
public class EquipmentDowntimeHandleReq extends CommonRequest {

    @ApiModelProperty(value = "机种ID")
    private String machineTypeId;

//    @ApiModelProperty(value = "机种名称")
//    private String machineTypeName;

    @ApiModelProperty(value = "设备ID")
    private String equipmentId;
//
//    @ApiModelProperty(value = "设备名称")
//    private String equipmentName;

}