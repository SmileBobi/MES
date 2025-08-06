package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("停机清料查询")
public class ShutdownCleanMaterialQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "产线")
    private String productionLineName;

    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "日期区间")
    private List<Date> createTimeInterval;

}
