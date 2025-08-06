package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "物料工序报工表")
public class MaterialProduceReportAddReq extends CommonRequest {




    @ApiModelProperty(value = "物料工序报工ID")
    private String reportId;


    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;


    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;


    @ApiModelProperty(value = "订单ID")
    private String orderId;


    @ApiModelProperty(value = "设备ID")
    private String equipmentId;


    @ApiModelProperty(value = "工序编码")
    private String procedureCode;


    @ApiModelProperty(value = "操作人")
    private String operationUser;


    @ApiModelProperty(value = "操作时间")
    private String operationTime;


    @ApiModelProperty(value = "报工类型")
    private String reportType;


    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    private Integer result;


    @ApiModelProperty(value = "额外信息")
    private String extraInfo;


}