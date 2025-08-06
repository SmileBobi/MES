package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "管理看板机种产量趋势返回参数")
public class ManageKanbanModelTrendOutputInfo extends BaseTimeIntervalEntity {

    @ApiModelProperty(value = "机种id")
    private String machineTypeId;

    @ApiModelProperty(value = "机种名称")
    private String name;

    @ApiModelProperty(value = "机种产量")
    private Long yield;
}