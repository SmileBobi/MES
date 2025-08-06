package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "激光报工初始化入参")
public class InitLaserReportReq{

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "初始化类型不能为空")
    private String initType;

    @ApiModelProperty(value = "磨具编号", required = true)
    private String abrasivesCode;

    @ApiModelProperty(value = "序列号", required = true)
    private String materialProductionCode;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

}
