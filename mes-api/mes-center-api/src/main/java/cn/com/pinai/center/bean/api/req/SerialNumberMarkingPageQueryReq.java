package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "序列号喷码表分页查询入参")
public class SerialNumberMarkingPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "序列号")
    private String serialNumber;

    @ApiModelProperty(value = "订单号")
    private String orderId;

    @ApiModelProperty(value = "状态(0:未生效，1：已生效)")
    private Integer status;

    @ApiModelProperty(value = "创建用户")
    private String createNickname;

    @ApiModelProperty(value = "创建时期区间")
    private List<Date> createTimeInterval;
}