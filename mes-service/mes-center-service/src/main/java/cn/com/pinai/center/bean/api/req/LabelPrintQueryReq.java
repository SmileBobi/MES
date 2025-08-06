package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("TCO标签查询")
public class LabelPrintQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "厂内批次编号")
    private String batchCode;

    @ApiModelProperty(value = "料号")
    private String materialCode;

    @ApiModelProperty(value = "打印人")
    private String createNickname;

    @ApiModelProperty(value = "打印日期区间")
    private List<Date> createTimeInterval;
}
