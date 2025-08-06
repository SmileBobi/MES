package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("TCO投料打印记录查询")
public class TcoFeedingPrintRecordQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "铜片类别")
    private String copperPlateModel;

    @ApiModelProperty(value = "原材料批次号")
    private String materialCode;

    @ApiModelProperty(value = "二维码")
    private String qrCode;

    @ApiModelProperty(value = "投料人")
    private String createNickname;

    @ApiModelProperty(value = "日期区间")
    private List<Date> createTimeInterval;


}
