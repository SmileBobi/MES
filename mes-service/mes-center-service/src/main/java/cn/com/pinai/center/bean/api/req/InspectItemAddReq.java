package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "检验项新增入参")
public class InspectItemAddReq extends CommonRequest {

    @ApiModelProperty(value = "检验项名称")
    private String inspectName;
}