package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "冶具保养预警")
public class GaugeUpkeepWarningPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "冶具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "冶具编码列表")
    private List<String> gaugeCodes;

    @ApiModelProperty(value = "冶具名称")
    private String gaugeName;

    @ApiModelProperty(value = "预警时间区间")
    private List<Date> warningTimeInterval;

    @ApiModelProperty(value = "预警状态")
    private String status;

    @ApiModelProperty(value = "治/模具类别：1 治具、2 模具")
    private String category;

}