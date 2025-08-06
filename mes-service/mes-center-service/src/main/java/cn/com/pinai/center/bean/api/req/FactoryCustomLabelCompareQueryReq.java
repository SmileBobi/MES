package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("TCO厂内客户标签对照表查询")
public class FactoryCustomLabelCompareQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "厂内批次编码")
    private String batchCode;

    @ApiModelProperty(value = "客户批次编码")
    private String customCode;

    @ApiModelProperty(value = "记录人")
    private String createNickname;

    @ApiModelProperty(value = "记录日期区间")
    private List<Date> createTimeInterval;

}
