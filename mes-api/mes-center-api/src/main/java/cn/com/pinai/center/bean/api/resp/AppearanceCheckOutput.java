package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "外形校验记录表返回参数")
public class AppearanceCheckOutput extends CommonOutput {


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

    @ApiModelProperty(value = "设备名称")
    @ExcelIgnore
    private String equipmentName;

    @ApiModelProperty(value = "产线ID")
    @ExcelProperty(value = "产线编号", index = 3)
    private String productionLineId;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "治具编号", index = 4)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelIgnore
    private String gaugeName;

    @ApiModelProperty(value = "班次：白，夜")
    @ExcelProperty(value = "班次", index = 5)
    private String shift;

    @ApiModelProperty(value = "贴膜周转标签")
    @ExcelProperty(value = "贴膜周转标签1", index = 6)
    private String filmTurnoverLabel;

    @ApiModelProperty(value = "贴膜周转标签2")
    @ExcelProperty(value = "贴膜周转标签2", index = 7)
    private String filmTurnoverLabel2;

    @ApiModelProperty(value = "贴膜周转标签3")
    @ExcelProperty(value = "贴膜周转标签3", index = 8)
    private String filmTurnoverLabel3;

    @ApiModelProperty(value = "贴膜周转标签4")
    @ExcelProperty(value = "贴膜周转标签4", index = 9)
    private String filmTurnoverLabel4;

    @ApiModelProperty(value = "周转标签")
    @ExcelProperty(value = "周转标签", index = 10)
    private String turnoverLabel;

    @ApiModelProperty(value = "周转数量")
    @ExcelProperty(value = "周转数量", index = 11)
    private Integer turnoverNum;

    @ApiModelProperty(value = "使用数量")
    @ExcelProperty(value = "使用数量", index = 12)
    private Integer useNum;

    @ApiModelProperty(value = "cu")
    @ExcelIgnore
    private Integer cu;

    @ApiModelProperty(value = "cu")
    @ExcelProperty(value = "Cu", index = 13)
    private String cuName;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "操作时间", index = 14)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelIgnore
    private Date updateTime;

    @ExcelProperty(value = "操作人", index = 15)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelIgnore
    private String updateUser;

    @ExcelIgnore
    private String createUserName;

    @ApiModelProperty(value = "批次号")
    @ExcelIgnore
    private String batchNumber;

    @ApiModelProperty(value = "日期")
    @ExcelIgnore
    private String date;
}