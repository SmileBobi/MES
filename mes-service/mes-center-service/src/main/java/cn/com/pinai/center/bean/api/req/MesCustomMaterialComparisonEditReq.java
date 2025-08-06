package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "客户物料对照信息编辑")
public class MesCustomMaterialComparisonEditReq extends CommonRequest {

    @ApiModelProperty(value = "编号")
    @NotBlank(message = "编号不能为空")
    private String serialNumber;

    @ApiModelProperty(value = "客户ID", required = true)
    @NotBlank(message = "客户不能为空")
    private String customId;

    @ApiModelProperty(value = "厂内料号", required = true)
    @NotBlank(message = "厂内料号不能为空")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号", required = true)
    @NotBlank(message = "客户料号不能为空")
    private String customMaterialNumber;

    @ApiModelProperty(value = "规格", required = true)
    @NotBlank(message = "规格不能为空")
    private String specification;

    @ApiModelProperty(value = "最新一次打印的包装箱号编码")
    private String printNumber;

}
