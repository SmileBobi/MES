package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @description TCO电测数据输出信息
 * @date 2024/11/05
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测数据输出信息")
public class TcoElectricalMeasurementOutInfo {
    @ApiModelProperty("ID")
    private Long id;

    @ApiModelProperty("设备编号")
    private String equipmentId;

    @ApiModelProperty("设备名称")
    private String equipmentName;

    @ApiModelProperty("产线编号")
    private String productionLineId;

    @ApiModelProperty("产线名称")
    private String productionLineName;

    @ApiModelProperty("机种id")
    private String machineTypeId;

    @ApiModelProperty("机种名称")
    private String machineTypeName;

    @ApiModelProperty("电阻上限")
    private Double resistanceUpperLimit;

    @ApiModelProperty("电阻下限")
    private Double resistanceLowerLimit;

    @ApiModelProperty("电阻值")
    private Double resistanceValue;

    @ApiModelProperty("班次")
    private String classes;

    @ApiModelProperty("结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;
}
