package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "设备良率预警")
public class EquipmentYieldWarningPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "设备编码列表")
    private List<String> equipmentIds;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "设备报工类型")
    private String reportType;

    @ApiModelProperty(value = "预警时间区间")
    private List<Date> warningTimeInterval;

}