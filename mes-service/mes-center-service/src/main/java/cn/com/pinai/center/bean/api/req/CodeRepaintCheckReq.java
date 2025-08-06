package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @Author:
 * @Description:
 * @Date: create in 2023/5/5 17:04
 */

@Data
@ApiModel(description = "喷码重绘检查参数")
public class CodeRepaintCheckReq extends CommonRequest {

    @ApiModelProperty(value = "选中的物料编号")
    @NotBlank(message = "物料编号不能为空")
    @NotNull
    private String materialCode;

    @ApiModelProperty(value = "旧序列号")
    @NotBlank(message = "旧序列号不能为空")
    @NotNull
    private String oldProductionCode;
}
