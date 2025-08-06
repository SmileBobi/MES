package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "物料箱号校验信息编辑")
public class PackageMaterialCheckEditReq extends CommonRequest {

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "订单编号不能为空")
    private String orderId;

    @ApiModelProperty(value = "厂内料号", required = true)
    @NotBlank(message = "厂内料号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "客户编码", required = true)
    @NotBlank(message = "客户编码不能为空")
    private String customId;

    @ApiModelProperty(value = "客户物料编码", required = true)
    @NotBlank(message = "客户物料编码不能为空")
    private String customMaterialCode;

    @ApiModelProperty(value = "内箱标签", required = true)
    @NotBlank(message = "内箱标签不能为空")
    private String innerBoxLabel;

    @ApiModelProperty(value = "外箱标签", required = true)
    @NotBlank(message = "外箱标签不能为空")
    private String outerBoxLabel;

    @ApiModelProperty(value = "序列号", required = true)
    @NotBlank(message = "序列号不能为空")
    private String serialNumber;

    @ApiModelProperty(value = "验证结果")
    private String validationResult;

}
