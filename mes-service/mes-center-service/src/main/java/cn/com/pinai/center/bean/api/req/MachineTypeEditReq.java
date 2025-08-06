package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 机器类型编辑要求
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
@ApiModel("机器类型编辑")
public class MachineTypeEditReq extends BaseMachineTypeReq {

    @ApiModelProperty("机种编号")
    @NotBlank(message = "机种不能为空")
    private String machineTypeId;
}
