package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "不良品维修信息新增参数")
public class DefectiveProductRepairAddReq extends CommonRequest {

    @ApiModelProperty(value = "序列号", required = true)
    @NotBlank(message = "序列号不能为空")
    private String materialProductionCode;

    @ApiModelProperty(value = "不良原因", required = true)
    @NotBlank(message = "不良原因不能为空")
    private String reason;

}
