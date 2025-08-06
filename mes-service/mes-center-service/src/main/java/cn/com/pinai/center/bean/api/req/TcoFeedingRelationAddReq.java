package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("TCO料号型号关联")
public class TcoFeedingRelationAddReq extends CommonRequest {

    @ApiModelProperty(value = "TCO料号")
    private String materialCode;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "条码长度限制")
    private Integer length;

}
