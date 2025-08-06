package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "返回参数")
public class EquipmentWarningOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "设备编号")
    @ExcelProperty(value = "设备编号", index = 0)
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备名称", index = 1)
    private String equipmentName;

    @ApiModelProperty(value = "异常类型（0-PLC、1-上位机、2-MES、3-人工上报、4-其他）")
    @ExcelProperty(value = "异常类型（0-PLC、1-上位机、2-MES、3-人工上报、4-其他）", index = 2)
    private Integer warningType;

    @ApiModelProperty(value = "异常编码")
    @ExcelProperty(value = "异常编码", index = 3)
    private String warningCode;

    @ApiModelProperty(value = "异常现象")
    @ExcelProperty(value = "异常编码", index = 4)
    private String warningAppearance;

    @ApiModelProperty(value = "异常原因")
    @ExcelProperty(value = "异常编码", index = 5)
    private String warningReason;

    @ApiModelProperty(value = "解决方式")
    @ExcelProperty(value = "解决方式", index = 6)
    private String warningSolution;

    @ApiModelProperty(value = "异常时间")
    @ExcelProperty(value = "异常时间", index = 7)
    private Date warningTime;

    @ApiModelProperty(value = "操作人名称")
    @ExcelProperty(value = "操作人名称", index = 8)
    private String createUser;

    @ApiModelProperty(value = "记录创建时间")
    @ExcelProperty(value = "记录创建时间", index = 9)
    private Date createTime;

    @ApiModelProperty(value = "请求参数")
    @ExcelIgnore
    private String requestData;

    @ApiModelProperty(value = "返回结果")
    @ExcelIgnore
    private String responseData;

    @ApiModelProperty(value = "异常描述")
    @ExcelIgnore
    private String errorMessage;


}