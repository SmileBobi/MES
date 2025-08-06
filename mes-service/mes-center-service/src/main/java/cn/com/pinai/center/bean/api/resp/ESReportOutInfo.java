package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "报工返参")
public class ESReportOutInfo extends CommonOutput {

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

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "机种")
    private String machineTypeName;

    @ApiModelProperty(value = "产线编码")
    private String productionLineId;

    @ApiModelProperty(value = "产线名称")
    private String productionLineName;

    @ApiModelProperty(value = "工序编码")
    private String procedureCode;

    @ApiModelProperty(value = "操作人")
    private String operationUser;

    @ApiModelProperty(value = "操作人名称")
    private String operationUsername;

    @ApiModelProperty(value = "操作时间")
    private Date operationTime;

    @ApiModelProperty(value = "报工类型")
    private String reportType;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "报工结果描述")
    private String resultDesc;

    @ApiModelProperty("包装箱号")
    private String packageCode;

    @ApiModelProperty(value = "额外信息")
    private String extraInfo;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "是否是尾箱")
    private String isTrunk;

}
