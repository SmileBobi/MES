package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "工站良率预警")
public class StationYieldWarningOutput extends CommonOutput {

    @ApiModelProperty(value = "预警编码")
    @ExcelIgnore
    private String warningId;

    @ApiModelProperty(value = "报工工站")
    @ExcelProperty(value = "报工工站", index = 0)
    private String stationName;

    @ApiModelProperty(value = "统计时间")
    @ExcelProperty(value = "统计时间", index = 1)
    private Date statisticsTime;

    @ApiModelProperty(value = "良品数")
    @ExcelProperty(value = "良品数", index = 2)
    private Integer currentOkCount;

    @ApiModelProperty(value = "不良数")
    @ExcelProperty(value = "不良数", index = 3)
    private Integer currentNgCount;

    @ApiModelProperty(value = "不良率")
    @ExcelProperty(value = "不良率", index = 4)
    private Double defectRate;

}