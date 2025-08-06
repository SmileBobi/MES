package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("TCO投料打印记录")
public class TcoFeedingPrintRecordAddReq extends CommonRequest {

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "铜片类别")
    private String copperPlateModel;

    @ApiModelProperty(value = "日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone = "GMT+8")
    private Date printTime;

    @ApiModelProperty(value = "班次")
    private String classes;

    @ApiModelProperty(value = "数量")
    private Integer count;

    @ApiModelProperty(value = "原材料批次号")
    private String materialCode;

    @ApiModelProperty(value = "二维码")
    private String qrCode;

    @ApiModelProperty(value = "剩余数量")
    private Integer residueCount;

    @ApiModelProperty(value = "已消耗数量")
    private Integer deductionOfRemainingQuantity = 0;

    @ApiModelProperty(value = "投料id")
    private Integer feedingId;

    private Integer id;
}
