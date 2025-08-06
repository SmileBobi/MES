package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "工艺路线工序设备出参")
public class PrWpEquipmentOutput extends CommonOutput {

    @ApiModelProperty(value = "唯一id")
    private Long id;

    @ApiModelProperty(value = "设备编号")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "工艺路线编号")
    private String processCode;

    @ApiModelProperty(value = "工序编号")
    private String workProcedureCode;
}