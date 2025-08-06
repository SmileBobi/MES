package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "设备良率预警")
public class EquipmentYieldWarningOutput extends CommonOutput {

    @ApiModelProperty(value = "预警编码")
    private String warningId;

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "良率下限")
    private Integer yieldLimit;

    @ApiModelProperty(value = "当前良率")
    private Integer currentYield;

    @ApiModelProperty(value = "设备报工类型")
    private String reportType;

    @ApiModelProperty(value = "预警时间")
    private Date warningTime;

}