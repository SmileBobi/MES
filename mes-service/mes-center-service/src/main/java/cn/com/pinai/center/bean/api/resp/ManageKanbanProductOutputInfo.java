package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "管理看板产品产量返回参数")
public class ManageKanbanProductOutputInfo {

    @ApiModelProperty(value = "机种id")
    private String code;

    @ApiModelProperty(value = "机种名称")
    private String name;

    @ApiModelProperty(value = "机种产量")
    private Long yield;
}