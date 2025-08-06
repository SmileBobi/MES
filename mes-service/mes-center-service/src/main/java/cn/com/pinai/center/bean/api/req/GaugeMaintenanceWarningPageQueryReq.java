package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "冶具维修预警")
public class GaugeMaintenanceWarningPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "冶具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "冶具编码列表")
    private List<String> gaugeCodes;

    @ApiModelProperty(value = "冶具名称")
    private String gaugeName;

    @ApiModelProperty(value = "预警时间区间")
    private List<Date> warningTimeInterval;

}