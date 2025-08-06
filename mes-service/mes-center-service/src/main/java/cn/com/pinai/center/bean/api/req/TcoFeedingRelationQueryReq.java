package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("TCO料号型号关联")
public class TcoFeedingRelationQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "日期区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "TCO料号")
    private String materialCode;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "条码长度限制")
    private Integer length;

    @ApiModelProperty(value = "投料人")
    private String createNickname;

}
