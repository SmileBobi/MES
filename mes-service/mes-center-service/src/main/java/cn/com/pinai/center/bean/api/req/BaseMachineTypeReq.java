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
@ApiModel("机种")
public class BaseMachineTypeReq extends CommonRequest {

    @ApiModelProperty("机种名称")
    @NotBlank(message = "机种名称不能为空")
    private String name;

    @ApiModelProperty("所属车间")
    @NotBlank(message = "所属车间不能为空")
    private String workshopId;

    @ApiModelProperty("机种备注")
    private String remark;
}
