package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/29 14:58
 */
@Data
@ApiModel(description = "返回参数")
public class NonScanReportOutput extends CommonOutput {
    private String workProcedureId;
    private String reportUser;
    @ApiModelProperty(value = "")
    @ExcelIgnore
    private String id;
    @ApiModelProperty(value = "报工编号")
    @ExcelProperty(value = "报工编号", index = 0)
    private String reportId;
    @ApiModelProperty(value = "订单编号")
    @ExcelProperty(value = "订单编号", index = 1)
    private String orderId;
    @ApiModelProperty(value = "厂内料号")
    @ExcelProperty(value = "厂内料号", index = 2)
    private String materialProductionCode;
    @ApiModelProperty(value = "工序编号")
    @ExcelProperty(value = "工序编号", index = 3)
    private String workProcedureCode;
    @ApiModelProperty(value = "工序名称")
    @ExcelProperty(value = "工序名称", index = 4)
    private String workProcedureName;
    @ApiModelProperty(value = "OK数量")
    @ExcelProperty(value = "OK数量", index = 5)
    private String okNum;
    @ApiModelProperty(value = "NG数量")
    @ExcelProperty(value = "NG数量", index = 6)
    private String ngNum;
    @ApiModelProperty(value = "报工时间")
    @ExcelProperty(value = "报工时间", index = 7)
    private Date reportTime;
    @ApiModelProperty(value = "报工人")
    @ExcelProperty(value = "", index = 8)
    private String reportUserName;
    @ApiModelProperty(value = "治具1")
    @ExcelProperty(value = "治具1", index = 9)
    private String gaugeCode1;
    @ApiModelProperty(value = "治具2")
    @ExcelProperty(value = "治具2", index = 10)
    private String gaugeCode2;
    @ApiModelProperty(value = "治具3")
    @ExcelProperty(value = "治具3", index = 11)
    private String gaugeCode3;
    @ApiModelProperty(value = "治具4")
    @ExcelProperty(value = "治具4", index = 12)
    private String gaugeCode4;
    @ApiModelProperty(value = "治具5")
    @ExcelProperty(value = "治具5", index = 13)
    private String gaugeCode5;
    @ApiModelProperty(value = "治具6")
    @ExcelProperty(value = "治具6", index = 14)
    private String gaugeCode6;
    @ApiModelProperty(value = "治具7")
    @ExcelProperty(value = "治具7", index = 15)
    private String gaugeCode7;
    @ApiModelProperty(value = "治具8")
    @ExcelProperty(value = "治具8", index = 16)
    private String gaugeCode8;
    @ApiModelProperty(value = "治具9")
    @ExcelProperty(value = "治具9", index = 17)
    private String gaugeCode9;
    @ApiModelProperty(value = "治具10")
    @ExcelProperty(value = "治具10", index = 18)
    private String gaugeCode10;
    @ApiModelProperty(value = "治具11")
    @ExcelProperty(value = "治具11", index = 19)
    private String gaugeCode11;
    @ApiModelProperty(value = "治具12")
    @ExcelProperty(value = "治具12", index = 20)
    private String gaugeCode12;
    @ApiModelProperty(value = "订单数量")
    @ExcelProperty(value = "订单数量", index = 21)
    private String plannedQuantity;

}
