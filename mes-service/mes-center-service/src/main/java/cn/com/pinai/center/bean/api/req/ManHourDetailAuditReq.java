package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 工时详情
 */
@Data
public class ManHourDetailAuditReq {
    @ApiModelProperty(name = "version" , value = "版本编码")
    @NotBlank(message = "版本编码不能为空")
    private String version;

    /** 状态 1-未审核 2-送审中 3-已审核 4-已作废 */
    @ApiModelProperty(name = "status" , value = "状态 1-未审核 2-送审中 3-已审核 4-已作废")
    @NotNull(message = "状态不能为空")
    private Long status;

    /** 物料编码 */
    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

}
