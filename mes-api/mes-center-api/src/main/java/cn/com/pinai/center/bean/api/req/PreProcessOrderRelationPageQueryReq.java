package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "前制程订单关联分页查询入参")
public class PreProcessOrderRelationPageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "前制程订单ID")
    private String preProcessOrderId;

    @ApiModelProperty(value = "创建开始时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人名称")
    private String createUsername;





}