package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class TrendOutput {
    @ApiModelProperty(value = "机种ID")
    private String machineTypeId;
    @ApiModelProperty(value = "曲线名称")
    private String name;
    @ApiModelProperty(value = "日期")
    private List<String> date;
    @ApiModelProperty(value = "数值")
    private List<Long> value;
}
