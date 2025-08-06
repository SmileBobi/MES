package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("新增工序请求")
public class WorkProcedureAddReq {

    @ApiModelProperty(value = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    @NotNull
    private String name;
}
