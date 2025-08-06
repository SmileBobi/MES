package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @description TCO电测数据分页查询参数
 * @date 2024/11/05
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测数据分页查询")
public class TcoElectricalMeasurementPageQueryReq extends PageQueryRequest {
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

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

    @ApiModelProperty("班次")
    private String classes;

    @ApiModelProperty("结果【1-OK;0-NG】")
    private Integer result;
}
