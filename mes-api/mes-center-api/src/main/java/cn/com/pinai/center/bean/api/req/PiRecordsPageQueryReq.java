package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "冲Pi信息分页查询")
public class PiRecordsPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "订单编号")
    private String orderId;

    @ApiModelProperty(value = "设备编号")
    private String deviceCode;

    @ApiModelProperty(value = "原料批次")
    private String rawMaterialBatch;

    @ApiModelProperty(value = "治具编码")
    private String gaugeCode;

    @ApiModelProperty(value = "周转标签")
    private String turnoverLabel;

    @ApiModelProperty(value = "Pi膜类别")
    private String piType;

    @ApiModelProperty(value = "创建人")
    private String createNickname;

    @ApiModelProperty(value = "创建时间间隔")
    private List<Date> createTimeInterval;

}
