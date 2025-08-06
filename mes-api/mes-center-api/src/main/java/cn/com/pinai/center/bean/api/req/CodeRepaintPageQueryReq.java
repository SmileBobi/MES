package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "序列号重绘表分页查询入参")
public class CodeRepaintPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "订单号")
    private String orderId;

    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "旧序列号")
    private String oldProductionCode;

    @ApiModelProperty(value = "新序列号")
    private String newProductionCode;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "保留至工序")
    private String keepWorkProcedureName;
}