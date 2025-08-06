package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "不良记录返参")
public class ScrapOrderOutInfo extends CommonOutput {

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "订单编码", index = 0)
    private String orderId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    @ExcelProperty(value = "序列号", index = 1)
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    @ExcelProperty(value = "料号", index = 2)
    private String materialCode;

    @ApiModelProperty(value = "操作类型")
    @ExcelIgnore
    private String operationType;

    @ApiModelProperty(value = "操作类型描述")
    @ExcelProperty(value = "操作类型", index = 3)
    private String operationTypeDesc;

    @ApiModelProperty(value = "操作时间")
    @ExcelProperty(value = "报工时间", index = 4)
    private Date operationTime;

    @ApiModelProperty(value = "操作人名称")
    @ExcelProperty(value = "负责人", index = 5)
    private String operationUsername;

    @ApiModelProperty(value = "操作人")
    @ExcelIgnore
    private String operationUser;

    @ApiModelProperty(value = "报工类型")
    @ExcelIgnore
    private String reportType;

    @ApiModelProperty(value = "报工类型描述")
    @ExcelProperty(value = "NG工站", index = 6)
    private String reportTypeDesc;

    @ApiModelProperty(value = "异常编码")
    @ExcelProperty(value = "异常编码", index = 7)
    private String errorCode;

    @ApiModelProperty(value = "异常原因")
    @ExcelProperty(value = "异常原因", index = 8)
    private String errorReason;

}
