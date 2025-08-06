package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 基本的机器类型要求
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
@ApiModel("产线")
public class BaseProductionLineReq extends CommonRequest {

    @ApiModelProperty("产线")
    @NotBlank(message = "产线不能为空")
    private String name;

    @ApiModelProperty("机种编号")
    @NotBlank(message = "机种编号不能为空")
    private String machineTypeId;

    @ApiModelProperty("备注")
    private String remark;
}
