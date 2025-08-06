package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.enums.OrderCloseStatusEnum;
import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("生产订单查询")
public class ProductionOrderQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "母订单")
    private String parentOrderId;

    @ApiModelProperty(value = "单据状态")
    private Integer status = ReviewStatusEnum.SUCCEED.getStatus();

    @ApiModelProperty(value = "结案状态")
    private Integer closeStatus = OrderCloseStatusEnum.NO.getStatus();

    @ApiModelProperty(value = "物料编号")
    private String materialCode;

    @ApiModelProperty(value = "工作中心名称")
    private String workCenterName;

    @ApiModelProperty(value = "凭证日期区间")
    private List<Date> certificateTimeInterval;

    @ApiModelProperty(value = "创建时期区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;
}
