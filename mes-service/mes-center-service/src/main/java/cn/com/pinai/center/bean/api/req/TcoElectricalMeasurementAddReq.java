package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @description TCO电测数据新增参数
 * @date 2024/11/05
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测数据新增参数")
public class TcoElectricalMeasurementAddReq extends CommonRequest {

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "机种名称", required = true)
    @NotBlank(message = "机种名称不能为空")
    private String machineTypeId;

    @ApiModelProperty(value = "电阻值", required = true)
    @NotNull(message = "电阻值不能为空")
    private Double resistanceValue;

}
