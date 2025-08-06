package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "治具使用情况返回参数")
public class GaugeUseOutput extends CommonOutput {

    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;

    @ApiModelProperty(value = "治具编号使用上限")
    private Integer upperLimit;

    @ApiModelProperty(value = "治具保存序列号个数")
    private Integer useCount;

}