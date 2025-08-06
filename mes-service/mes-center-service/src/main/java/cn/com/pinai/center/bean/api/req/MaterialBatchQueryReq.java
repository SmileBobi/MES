package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "物料产品批次缓存查询入参")
public class MaterialBatchQueryReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码")
    @NotNull(message = "物料编码不能为空")
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "设备编号")
    @NotNull(message = "设备编号不能为空")
    @NotBlank(message = "设备编号不能为空")
    private String equipment;
}