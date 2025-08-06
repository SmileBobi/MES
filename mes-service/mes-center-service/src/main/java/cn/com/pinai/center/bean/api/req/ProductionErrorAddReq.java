package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "生产异常原因表新增入参")
public class ProductionErrorAddReq extends CommonRequest {

    @ApiModelProperty(value = "异常编码")
    private String errorCode;

    @ApiModelProperty(value = "异常原因")
    private String errorReason;
}