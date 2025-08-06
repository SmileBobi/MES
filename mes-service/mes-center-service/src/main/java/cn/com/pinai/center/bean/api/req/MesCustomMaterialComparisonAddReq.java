package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "客户物料对照信息")
public class MesCustomMaterialComparisonAddReq extends CommonRequest {

    @ApiModelProperty(value = "客户ID", required = true)
    @NotBlank(message = "客户不能为空")
    @Length(max = 8, message = "客户ID不能超过8位")
    private String customId;

    @ApiModelProperty(value = "厂内料号", required = true)
    @NotBlank(message = "厂内料号不能为空")
    @Length(max = 50, message = "场内料号不能超过50位")
    private String factoryMaterialNumber;

    @ApiModelProperty(value = "客户料号", required = true)
    @NotBlank(message = "客户料号不能为空")
    @Length(max = 32, message = "客户料号不能超过32位")
    private String customMaterialNumber;

    @ApiModelProperty(value = "规格", required = true)
    @NotBlank(message = "规格不能为空")
    @Length(max = 200, message = "规格不能超过200位")
    private String specification;

    @ApiModelProperty(value = "最新一次打印的包装箱号编码")
    private String printNumber;
}
