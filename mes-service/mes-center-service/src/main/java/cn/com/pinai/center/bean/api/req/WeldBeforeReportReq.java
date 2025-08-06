package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "焊接前报工入参")
public class WeldBeforeReportReq extends BaseMaterialProduceReportReq {

    @ApiModelProperty(value = "订单编号", required = true)
    @NotBlank(message = "订单编号不能为空")
    private String orderId;

    @ApiModelProperty(value = "磨具编号", required = true)
    @NotBlank(message = "磨具编号不能为空")
    private String abrasivesCode;

    @ApiModelProperty(value = "物料编号", required = true)
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "点位信息", required = true)
    @NotNull(message = "点位信息不能为空")
    private Integer pointInfo;

    @ApiModelProperty(value = "原材料批次号", required = true)
    @NotBlank(message = "原材料批次号不能为空")
    @NotNull(message = "原材料批次号不能为空")
    private String tcoLot;

    @ApiModelProperty(value = "摆放位置", required = true)
    @NotBlank(message = "摆放位置不能为空")
    @NotNull(message = "摆放位置不能为空")
    private String position;

    @ApiModelProperty(value = "总点位数", required = true)
    @NotNull(message = "总点位数不能为空")
    private Integer pointsNum;

    @ApiModelProperty(value = "是否启用TcoLot校验：开启 true ，关闭 false", required = true)
    @NotNull(message = "TcoLot校验不能为空")
    private Boolean isTcoLotCheck;
}
