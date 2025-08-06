package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("设备停机状态查询")
public class ShutdownCleanMaterialEquipmentQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "设备ID")
    private String equipmentId;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "日期区间")
    private List<Date> createTimeInterval;

}
