package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.constant.CommonOutput;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "前制程追溯")
public class PreProcessTraceabilityOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编号", index = 0)
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号")
    @ExcelProperty(value = "物料编码", index = 1)
    private String materialCode;

    @ApiModelProperty(value = "设备ID")
    @ExcelProperty(value = "设备编号", index = 2)
    private String equipmentId;

    @ApiModelProperty(value = "产线ID")
    @ExcelProperty(value = "产线编号", index = 3)
    private String productionLineId;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "模/治具编号", index = 4)
    private String gaugeCode;

    @ApiModelProperty(value = "班次：白，夜")
    @ExcelProperty(value = "班次", index = 5)
    private String shift;

    @ApiModelProperty(value = "站别")
    @ExcelProperty(value = "站别", index = 6)
    private String siteType;

    @ApiModelProperty(value = "产品序列号")
    @ExcelProperty(value = "产品序列号", index = 7)
    private String materialProductionCode;

    @ApiModelProperty(value = "贴膜周转标签")
    @ExcelProperty(value = "贴膜周转标签", index = 8)
    private String filmTurnoverLabel;

    @ApiModelProperty(value = "周转标签")
    @ExcelProperty(value = "周转标签", index = 9)
    private String turnoverLabel;

    @ApiModelProperty(value = "原料标签")
    @ExcelProperty(value = "原料标签", index = 10)
    private String materialLabel;

    @ApiModelProperty(value = "原料批次")
    @ExcelProperty(value = "原料批次", index = 11)
    private String rawMaterialBatch;

    @ApiModelProperty(value = "cu")
    @ExcelProperty(value = "Cu", index = 12)
    private String cuName;

    @ExcelProperty(value = "操作人", index = 13)
    private String createUser;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "操作时间", index = 14)
    private Date createTime;


}
