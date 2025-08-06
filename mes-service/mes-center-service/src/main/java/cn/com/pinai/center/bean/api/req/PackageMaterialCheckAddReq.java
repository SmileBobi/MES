package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "物料箱号校验信息")
public class PackageMaterialCheckAddReq extends CommonRequest {

    @ApiModelProperty(value = "订单编号")
    @NotBlank(message = "订单编号不能为空")
    @Length(max = 50, message = "订单编号不能超过50位")
    private String orderId;

    @ApiModelProperty(value = "厂内料号")
    @NotBlank(message = "厂内料号不能为空")
    @Length(max = 50, message = "厂内料号不能超过50位")
    private String materialCode;

    @ApiModelProperty(value = "客户编码")
    @NotBlank(message = "客户编码不能为空")
    @Length(max = 50, message = "客户编码不能超过50位")
    private String customId;

    @ApiModelProperty(value = "客户物料编码")
    @NotBlank(message = "客户物料编码不能为空")
    @Length(max = 50, message = "客户物料编码不能超过50位")
    private String customMaterialCode;

    @ApiModelProperty(value = "内箱标签", required = true)
    @NotBlank(message = "内箱标签不能为空")
    @Length(max = 50, message = "内箱标签不能超过50位")
    private String innerBoxLabel;

    @ApiModelProperty(value = "外箱标签", required = true)
    @NotBlank(message = "外箱标签不能为空")
    @Length(max = 50, message = "外箱标签不能超过50位")
    private String outerBoxLabel;

    @ApiModelProperty(value = "验证结果")
    private String validationResult;

    @ApiModelProperty(value = "序列号", required = true)
    @NotBlank(message = "序列号不能为空")
    @Length(max = 50, message = "序列号不能超过50位")
    private String serialNumber;

}
