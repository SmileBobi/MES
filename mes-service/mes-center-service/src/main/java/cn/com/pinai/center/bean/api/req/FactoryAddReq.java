package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("新增工厂请求")
public class FactoryAddReq {

    @ApiModelProperty(value = "工厂名称")
    @NotBlank(message = "工厂名称不能为空")
    @NotNull
    private String name;

    @ApiModelProperty(value = "备注")
    private String remarks;
}
