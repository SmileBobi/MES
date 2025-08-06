package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "考察范围新增参数")
public class ExaminationScopeAddReq extends CommonRequest {

    @ApiModelProperty(value = "机种名称", required = true)
    @NotBlank(message = "机种名称不能为空")
    private String machineTypeName;

    @ApiModelProperty(value = "范围名称", required = true)
    @NotBlank(message = "范围名称不能为空")
    private String scopeName;
}
