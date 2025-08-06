package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "序列号重绘表新增入参")
public class CodeRepaintAddReq extends CommonRequest {




    @ApiModelProperty(value = "旧序列号")
    private String oldProductionCode;


    @ApiModelProperty(value = "新序列号")
    private String newProductionCode;


}