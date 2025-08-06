package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "分页查询入参")
public class CCDPointDataPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "订单id")
    private String orderId;

    @ApiModelProperty(value = "序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "创建时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}