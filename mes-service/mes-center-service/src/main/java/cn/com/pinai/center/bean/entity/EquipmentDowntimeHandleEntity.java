package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author sw
 * @date 2022/4/27 11:29
 */
@Data
public class EquipmentDowntimeHandleEntity {

    @ApiModelProperty(value = "机种ID")
    private String machineTypeId;

//    @ApiModelProperty(value = "机种名称")
//    private String machineTypeName;

    @ApiModelProperty(value = "设备ID")
    private String equipmentId;

//    @ApiModelProperty(value = "设备名称")
//    private String equipmentName;
}
