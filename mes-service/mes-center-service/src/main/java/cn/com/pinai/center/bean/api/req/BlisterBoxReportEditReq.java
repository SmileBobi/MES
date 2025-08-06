package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "吸塑盒报工表编辑入参")
public class BlisterBoxReportEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "单据编号")
    private String reportId;


    @ApiModelProperty(value = "原材料批次")
    private String rawMaterialBatch;


    @ApiModelProperty(value = "产线ID")
    private String productionLineId;


    @ApiModelProperty(value = "产线名称")
    private String productionLineName;


    @ApiModelProperty(value = "设备ID")
    private String equipmentId;


    @ApiModelProperty(value = "设备名称")
    private String equipmentName;


    @ApiModelProperty(value = "电阻值上限")
    private Double resistanceUpperLimit;


    @ApiModelProperty(value = "电阻值下限")
    private Double resistanceLowerLimit;


    @ApiModelProperty(value = "电阻值")
    private Double resistance;


    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    private Integer result;


    @ApiModelProperty(value = "操作人")
    private String operationUser;


    @ApiModelProperty(value = "操作时间")
    private Date operationTime;


}