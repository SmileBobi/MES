package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "焊接报工入参")
public class WeldReportReq extends BaseMaterialProduceReportReq {

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "订单编号不能为空")
    private String orderId;

    @ApiModelProperty(value = "磨具编号", required = true)
    @NotBlank(message = "磨具编号不能为空")
    private String abrasivesCode;

    @ApiModelProperty(value = "物料编号", required = true)
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "报工结果", required = true)
    private Integer result = OkNgEnum.OK.getCode();

    @ApiModelProperty(value = "报工类型", required = true)
    private String reportType = ReportTypeEnum.SOLDERING.getType();

    @ApiModelProperty(value = "原材料批次号1", required = true)
    @NotBlank(message = "原材料批次号(TCO LOT1)不能为空")
    @NotNull(message = "原材料批次号(TCO LOT1)不能为空")
    private String tcoLot1;

    @ApiModelProperty(value = "原材料批次号2", required = true)
    private String tcoLot2;

    @ApiModelProperty(value = "原材料批次号3", required = true)
    private String tcoLot3;

    @ApiModelProperty(value = "原材料批次号4", required = true)
    private String tcoLot4;

    @ApiModelProperty(value = "是否启用TcoLot校验：开启 true ，关闭 false", required = true)
    @NotNull(message = "TcoLot校验不能为空")
    private Boolean isTcoLotCheck;

    @ApiModelProperty(value = "cu1标签", required = true)
    private String cu1;

    @ApiModelProperty(value = "cu2标签", required = true)
    private String cu2;

    @ApiModelProperty(value = "cu3标签", required = true)
    private String cu3;

    @ApiModelProperty(value = "cu4标签", required = true)
    private String cu4;

    @ApiModelProperty(value = "cu5标签", required = true)
    private String cu5;

    @ApiModelProperty(value = "cu6标签", required = true)
    private String cu6;

    @ApiModelProperty(value = "cu7标签", required = true)
    private String cu7;
}
