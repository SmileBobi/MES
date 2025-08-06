package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("TCO标签")
public class AddLabelPrintReq extends CommonRequest {
    @ApiModelProperty(value = "厂内批次编码")
    private String batchCode;

    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "本箱数量")
    private Integer count;

    @ApiModelProperty(value = "全检")
    private String fullInspection;

    @ApiModelProperty(value = "目检")
    private String visualInspection;

    @ApiModelProperty(value = "线别")
    private String lineType;

    @ApiModelProperty(value = "班次")
    private String classes;

    @ApiModelProperty(value = "GNG")
    private String gng;

    @ApiModelProperty(value = "投料时间")
    private Date feedingTime;

    @ApiModelProperty(value = "投料总数量")
    private Integer feedingCount;

    @ApiModelProperty(value = "打印数量")
    private Integer printNum;

}
