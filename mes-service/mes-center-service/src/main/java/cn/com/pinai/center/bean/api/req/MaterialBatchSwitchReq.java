package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "物料产品批次切换查询入参")
public class MaterialBatchSwitchReq extends CommonRequest {

    @ApiModelProperty(value = "切换类型：1 tcoLot1,2 tcoLot2,3 tcoLot3,4 tcoLot4")
    @NotNull(message = "物料编码不能为空")
    private Integer type;

    @ApiModelProperty(value = "原批次")
    @NotNull(message = "原批次不能为空")
    @NotBlank(message = "原批次不能为空")
    private String OldBatchValue;

    @ApiModelProperty(value = "更换批次")
    @NotNull(message = "更换批次不能为空")
    @NotBlank(message = "更换批次不能为空")
    private String newBatchValue;

    @ApiModelProperty(value = "物料编码")
    @NotNull(message = "物料编码不能为空")
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "设备编号")
    @NotNull(message = "设备编号不能为空")
    @NotBlank(message = "设备编号不能为空")
    private String equipment;

    @ApiModelProperty(value = "产线编号")
    @NotNull(message = "产线编号不能为空")
    @NotBlank(message = "产线编号不能为空")
    private String productionLineId;
}