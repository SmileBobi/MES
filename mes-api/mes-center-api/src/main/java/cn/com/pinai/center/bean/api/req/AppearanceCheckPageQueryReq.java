package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "外形校验记录表分页查询入参")
public class AppearanceCheckPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "设备ID")
    private String equipmentId;

    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;

    @ApiModelProperty(value = "贴膜周转标签1")
    private String filmTurnoverLabel;

    @ApiModelProperty(value = "贴膜周转标签2")
    private String filmTurnoverLabel2;

    @ApiModelProperty(value = "贴膜周转标签3")
    private String filmTurnoverLabel3;

    @ApiModelProperty(value = "贴膜周转标签4")
    private String filmTurnoverLabel4;

    @ApiModelProperty(value = "周转标签")
    private String turnoverLabel;

    @ApiModelProperty(value = "操作时间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "操作人")
    private String createNickname;
}