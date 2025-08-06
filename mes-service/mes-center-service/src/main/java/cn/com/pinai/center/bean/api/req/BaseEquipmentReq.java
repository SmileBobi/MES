package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 基本的机器类型要求
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
public class BaseEquipmentReq extends CommonRequest {

    @ApiModelProperty("设备编号")
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;


    @ApiModelProperty("设备")
    @NotBlank(message = "设备不能为空")
    private String name;

    @ApiModelProperty("所属产线名称")
    @NotBlank(message = "所属产线名称不能为空")
    private String productionLineId;

    @ApiModelProperty("良率预警下限")
    @NotNull(message = "良率预警下限不能为空")
    private Integer lowerLimit;

    @ApiModelProperty("备注")
    private String remark;
}
