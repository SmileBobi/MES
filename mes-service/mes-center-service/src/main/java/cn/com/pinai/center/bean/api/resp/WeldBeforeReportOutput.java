package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "3514线焊接前报工明细表返回参数")
public class WeldBeforeReportOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "物料编号")
    private String materialCode;

    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    private String gaugeName;

    @ApiModelProperty(value = "点位信息")
    private Integer pointInfo;

    @ApiModelProperty(value = "设备编号")
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "原材料批次号")
    private String tcoLot;

    @ApiModelProperty(value = "摆放位置")
    private String position;

    @ApiModelProperty(value = "总点位数")
    private Integer pointsNum;

    @ApiModelProperty(value = "操作人")
    private String operationUser;

    @ApiModelProperty(value = "操作时间")
    private Date operationTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

}