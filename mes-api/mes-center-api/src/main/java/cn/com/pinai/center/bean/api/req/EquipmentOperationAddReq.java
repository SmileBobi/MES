package cn.com.pinai.center.bean.api.req;


import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "设备操作 ")
@Builder
public class EquipmentOperationAddReq extends CommonRequest {

    @ApiModelProperty(value = "操作编号")
    private String operationId;

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "状态:已经绑定、解除绑定")
    private Integer status;

    @ApiModelProperty(value = "创建用户编号")
    @NotBlank(message = "创建用户编号不能为空")
    private String createUserId;

    @ApiModelProperty(value = "创建用户姓名")
    @NotBlank(message = "创建用户姓名不能为空")
    private String createUser;

}