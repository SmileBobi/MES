package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 工时详情
 */
@Data
public class ManHourCalculationOutput {

    @ApiModelProperty(name = "manPowerTotal" , value = "标准总人力")
    private BigDecimal manPowerTotal;

    @ApiModelProperty(name = "manHourCalculationList" , value = "工序信息")
    private List<ManHourCalculationOutInfo> manHourCalculationList;
}
