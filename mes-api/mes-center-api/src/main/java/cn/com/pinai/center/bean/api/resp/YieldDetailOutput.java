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
 * @Date: create in 2023/2/9 15:52
 */
@Data
@ApiModel(description = "返回参数")
public class YieldDetailOutput extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private String id;
    @ApiModelProperty(value = "告警单号")
    @ExcelProperty(value = "告警单号", index = 0)
    private String warnId;
    @ApiModelProperty(value = "物料编码")
    @ExcelProperty(value = "物料编码", index = 1)
    private String materialProductionCode;
    @ApiModelProperty(value = "设备ID")
    @ExcelProperty(value = "设备ID", index = 2)
    private String equipmentId;
    @ApiModelProperty(value = "治具ID")
    @ExcelProperty(value = "治具ID", index = 3)
    private String gaugeId;
    @ApiModelProperty(value = "报工结果")
    @ExcelProperty(value = "报工结果", index = 4)
    private String result;
    @ApiModelProperty(value = "报工时间")
    @ExcelProperty(value = "报工时间", index = 5)
    private Date reportTime;

}
