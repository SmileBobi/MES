package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("设备信息")
public class EquipmentOutInfo extends CommonOutput {

    @ApiModelProperty("设备编号")
    private String equipmentId;

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("审核状态")
    private Integer status;

    @ApiModelProperty("用户绑定机台状态")
    private Integer bindStatus;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("产线编号")
    private String productionLineId;

    @ApiModelProperty("产线名称")
    private String productionLineName;

    @ApiModelProperty("良率预警下限")
    private Integer lowerLimit;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户")
    private String createUser;

    @ApiModelProperty("创建用户名称")
    private String createUserName;

    @ApiModelProperty("修改用户名称")
    private String updateUserName;

}
