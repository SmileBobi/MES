package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "扫码报工表表")
public class ScanCodeReportPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "工单号")
    private String orderId;

    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "箱号")
    private String packageCode;

    @ApiModelProperty(value = "解绑标识，1 解绑 0 正常")
    private Integer unbindSign;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> operationTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}