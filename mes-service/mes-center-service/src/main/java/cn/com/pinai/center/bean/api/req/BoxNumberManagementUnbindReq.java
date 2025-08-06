package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "箱号管理解除绑定信息")
public class BoxNumberManagementUnbindReq extends CommonRequest {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "工序编号")
    private String workProcedureCode;
}
