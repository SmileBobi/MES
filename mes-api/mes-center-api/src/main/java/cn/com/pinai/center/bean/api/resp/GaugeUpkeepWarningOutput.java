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
public class GaugeUpkeepWarningOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "单据编码", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "预警阈值")
    @ExcelProperty(value = "预警阈值", index = 2)
    private Integer warningThreshold;

    @ApiModelProperty(value = "当前阈值")
    @ExcelProperty(value = "当前阈值", index = 3)
    private Integer currentThreshold;


    @ApiModelProperty(value = "预警状态:预警中、已保养")
    @ExcelIgnore
    private Integer status;

    @ApiModelProperty(value = "预警状态:预警中、已保养")
    @ExcelIgnore
    private String statusDesc;

    @ApiModelProperty(value = "预警日期")
    @ExcelProperty(value = "预警日期", index = 4)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date warningTime;

    @ApiModelProperty(value = "治/模具类别：1 治具、2 模具")
    @ExcelIgnore
    private Integer category;


}