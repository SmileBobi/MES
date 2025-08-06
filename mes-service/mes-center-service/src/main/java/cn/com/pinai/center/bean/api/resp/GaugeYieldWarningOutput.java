package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "冶具良率预警")
public class GaugeYieldWarningOutput extends CommonOutput {

    @ApiModelProperty(value = "预警编码")
    private String warningId;

    @ApiModelProperty(value = "冶具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "冶具名称")
    private String gaugeName;

    @ApiModelProperty(value = "良率下限")
    private Integer yieldLimit;

    @ApiModelProperty(value = "当前良率")
    private Integer currentYield;

    @ApiModelProperty(value = "预警时间")
    private Date warningTime;

}