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
public class GaugeMaintenanceWarningOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "治具编号")
    @ExcelProperty(value = "单据编码", index = 0)
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @ExcelProperty(value = "治具名称", index = 1)
    private String gaugeName;

    @ApiModelProperty(value = "开始维修时间")
    @ExcelProperty(value = "开始维修时间", index = 2)
    private Date maintenanceStartTime;

    @ApiModelProperty(value = "超时时长")
    @ExcelProperty(value = "超时时长", index = 3)
    private Integer timeoutDuration;


    @ApiModelProperty(value = "预警状态:预警中、已完成")
    @ExcelIgnore
    private Integer status;

    @ApiModelProperty(value = "预警状态:预警中、已完成")
    @ExcelIgnore
    private String statusDesc;

    @ApiModelProperty(value = "预警日期")
    @ExcelProperty(value = "预警日期", index = 4)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date warningTime;


}