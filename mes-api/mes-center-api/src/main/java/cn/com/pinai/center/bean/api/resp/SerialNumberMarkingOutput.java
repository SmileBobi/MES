package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "序列号喷码表返回参数")
public class SerialNumberMarkingOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "序列号")
    @ExcelProperty(value = "序列号", index = 0)
    private String serialNumber;

    @ApiModelProperty(value = "明码")
    @ExcelProperty(value = "序列号", index = 1)
    private String plainCode;

    @ApiModelProperty(value = "物料编码")
    @ExcelProperty(value = "物料编码", index = 2)
    private String materialCode;

    @ApiModelProperty(value = "订单号")
    @ExcelProperty(value = "订单号", index = 3)
    private String orderId;

    @ApiModelProperty(value = "生产日期(类型有yyMMdd、yMMdd、ywwd)")
    @ExcelIgnore
    private String productTime;

    @ApiModelProperty(value = "生产线体班别")
    @ExcelIgnore
    private String lineClass;

    @ApiModelProperty(value = "状态(0:未生效，1：已生效)")
    @ExcelIgnore
    private Integer status;

    @ApiModelProperty(value = "状态描述")
    @ExcelProperty(value = "状态", index = 4)
    private String statusDesc;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 5)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @ExcelProperty(value = "更新时间", index = 6)
    private Date updateTime;

    @ApiModelProperty(value = "创建人")
    @ExcelProperty(value = "创建人", index = 7)
    private String createUser;

    @ApiModelProperty(value = "更新人")
    @ExcelProperty(value = "更新人", index = 8)
    private String updateUser;

}