package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "贴膜信息新增参数")
public class FilmApplicationAddReq extends CommonRequest {

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "订单编号不能为空")
    private String orderId;

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "操作人", required = true)
    @NotBlank(message = "操作人不能为空")
    private String createUser;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "产线", required = true)
    @NotBlank(message = "产线不能为空")
    private String productionLine;

    @ApiModelProperty(value = "治具编码", required = true)
    @NotBlank(message = "治具编码不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "Cu周转标签", required = true)
    @NotBlank(message = "Cu周转标签不能为空")
    private String cuLabel;

    @ApiModelProperty(value = "PI正膜标签", required = true)
    @NotBlank(message = "PI正膜标签不能为空")
    private String piPositiveLabel;

    @ApiModelProperty(value = "PI反膜标签", required = true)
    @NotBlank(message = "PI反膜标签不能为空")
    private String piNegativeLabel;

    @ApiModelProperty(value = "Cu剩余数量", required = true)
    @NotNull(message = "Cu剩余数量不能为空")
    private Integer cuSurplusQuantity;

    @ApiModelProperty(value = "正膜剩余数量", required = true)
    @NotNull(message = "正膜剩余数量不能为空")
    private Integer positiveSurplusQuantity;

    @ApiModelProperty(value = "反膜剩余数量", required = true)
    @NotNull(message = "反膜剩余数量不能为空")
    private Integer negativeSurplusQuantity;

    @ApiModelProperty(value = "计划数量", required = true)
    @NotNull(message = "计划数量不能为空")
    private Integer planQuantity;

    @ApiModelProperty(value = "生产数量")
    private Integer productQuantity;

    @ApiModelProperty(value = "标准周转数量")
    private Integer standardTurnoverQuantity;
}
