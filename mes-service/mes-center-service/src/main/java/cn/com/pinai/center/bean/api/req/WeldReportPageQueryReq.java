package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "")
public class WeldReportPageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "物料工序报工ID")
    private String reportId;


    @ApiModelProperty(value = "工序编码")
    private String procedureCode;


    @ApiModelProperty(value = "产品序列号")
    private String productionCode;


    @ApiModelProperty(value = "订单编号")
    private String orderId;


    @ApiModelProperty(value = "物料名称")
    private String materialName;


    @ApiModelProperty(value = "物料编号")
    private String materialCode;


    @ApiModelProperty(value = "设备编号")
    private String equipmentId;


    @ApiModelProperty(value = "设备名称")
    private String equipmentName;


    @ApiModelProperty(value = "报工结果")
    private Integer result;


    @ApiModelProperty(value = "报工类型")
    private String reportType;


}