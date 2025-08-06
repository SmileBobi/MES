package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class TestDataPreviewEntity {

    @ApiModelProperty(name = "xAxisData" , value = "X轴数据")
    private List<String> xAxisData;

    @ApiModelProperty(name = "yAxisMin" , value = "Y轴最小值")
    private Double yAxisMin;

    @ApiModelProperty(name = "yAxisMax" , value = "Y轴最大值")
    private Double yAxisMax;

    @ApiModelProperty(name = "seriesData" , value = "series数据")
    private List<BigDecimal> seriesData;

    @ApiModelProperty(name = "seriesUpperLimitData" , value = "series上限数据")
    private List<BigDecimal> seriesUpperLimitData;

    @ApiModelProperty(name = "seriesLowerLimitData" , value = "series下限数据")
    private List<BigDecimal> seriesLowerLimitData;

    @ApiModelProperty(name = "seriesAverageData" , value = "series平均线数据")
    private List<BigDecimal> seriesAverageData;

}
