package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "报工表")
public class ESReportPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料工序报工ID")
    private String reportId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "设备ID")
    private String equipmentId;

    @ApiModelProperty(value = "报工类型")
    private String reportType;

    @ApiModelProperty(value = "锁定状态【1-已锁定;0-未锁定】")
    private Integer reportLock;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> operationTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

    @ApiModelProperty(value = "机种编码")
    private String machineTypeId;

    @ApiModelProperty(value = "异常编码")
    private String errorCode;

    @ApiModelProperty(value = " 箱号")
    private String packageCode;

}