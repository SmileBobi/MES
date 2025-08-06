package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "冶具保养预警查询入参")
public class GaugeUpkeepWarningQueryReq extends CommonRequest {

    @ApiModelProperty(value = "设备编码列表")
    private List<String> gaugeCodes;

    @ApiModelProperty(value = "预警时间区间")
    private List<Date> warningTimeInterval;

}
