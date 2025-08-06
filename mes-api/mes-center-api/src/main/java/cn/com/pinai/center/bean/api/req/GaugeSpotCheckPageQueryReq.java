package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "分页查询入参")
public class GaugeSpotCheckPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "治具编号")
    private String gaugeCode;

}