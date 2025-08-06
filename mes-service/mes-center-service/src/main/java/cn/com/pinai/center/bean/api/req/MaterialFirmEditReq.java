package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "料号厂商信息修改参数")
public class MaterialFirmEditReq extends CommonRequest {

    private Long id;

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "厂商", required = true)
    @NotBlank(message = "厂商")
    private String firm;

}
