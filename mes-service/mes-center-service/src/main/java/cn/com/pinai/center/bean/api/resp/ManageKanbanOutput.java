package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "管理看板配置表返回参数")
public class ManageKanbanOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "机种产量")
    private String modelOutput;

    @ApiModelProperty(value = "产品产量")
    private String productOutput;

    @ApiModelProperty(value = "机种产量趋势")
    private String modelOutputTrend;

    @ApiModelProperty(value = "设备宕机次数（机种id)")
    private String downtimeMachineTypeId;

    @ApiModelProperty(value = "设备宕机次数（设备id）")
    private String downtimeEquipmentId;

    @ApiModelProperty(value = "产品达成率（机种id）")
    private String achievementRateMachineTypeId;

    @ApiModelProperty(value = "产品达成率趋势")
    private String productAchievementRateTrend;

    @ApiModelProperty(value = "机种不良（机种id）")
    private String poorMachineTypeId;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

}