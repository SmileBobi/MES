package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "编辑入参")
public class PackageTransferEditReq extends CommonRequest {

    @ApiModelProperty(value = "单据编号")
    @NotBlank(message = "转移单据编号不能为空")
    @NotNull(message = "转移单据编号不能为空")
    private String transferCode;


    @ApiModelProperty(value = "新箱号")
    @NotBlank(message = "新箱号不能为空")
    @NotNull(message = "新箱号不能为空")
    private String newPackage;

    @ApiModelProperty(value = "旧箱号")
    @NotBlank(message = "旧箱号不能为空")
    @NotNull(message = "旧箱号不能为空")
    private String oldPackage;

    @ApiModelProperty(value = "产品序列号")
    @NotBlank(message = "产品序列号不能为空")
    @NotNull(message = "产品序列号不能为空")
    private String materialProductionCode;

    @ApiModelProperty(value = "旧 物料编码 / 料号")
    @NotBlank(message = "旧物料编码不能为空")
    @NotNull(message = "旧物料编码不能为空")
    private String oldMaterialCode;

    @ApiModelProperty(value = "新 物料编码 / 料号")
    @NotBlank(message = "新物料编码不能为空")
    @NotNull(message = "新物料编码不能为空")
    private String newMaterialCode;

    @ApiModelProperty(value = "订单编号")
    @NotBlank(message = "订单编号不能为空")
    @NotNull(message = "订单编码不能为空")
    private String orderId;


}