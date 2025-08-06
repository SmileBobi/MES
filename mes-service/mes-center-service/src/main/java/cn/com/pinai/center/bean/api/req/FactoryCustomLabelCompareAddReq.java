package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("TCO厂内客户标签对照表新增入参")
public class FactoryCustomLabelCompareAddReq extends CommonRequest {

    @ApiModelProperty(value = "厂内批次编码")
    private String batchCode;

    @ApiModelProperty(value = "客户批次编码")
    private String customCode;

}
