package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "管理看板配置表分页查询入参")
public class ManageKanbanPageQueryReq extends PageQueryRequest {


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


}