package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(value = "扫码报工入参")
public class ScanCodeReportReq {

    @ApiModelProperty(value = "工单号", required = true)
    @NotBlank(message = "工单号不能为空")
    private String orderId;

    @ApiModelProperty(value = "物料编码", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "物料名称")
    private String materialName;

    @ApiModelProperty(value = "产品序列号", required = true)
    @NotBlank(message = "产品序列号不能为空")
    private String materialProductionCode;

    @ApiModelProperty(value = "箱号", required = true)
    @NotBlank(message = "箱号不能为空")
    private String packageCode;

    @ApiModelProperty(value = "满箱数", required = true)
    @NotNull(message = "满箱数不能为空")
    private Integer packageCapacity;

    @ApiModelProperty(value = "客户")
    private String customId;

    @ApiModelProperty(value = "包装时间")
//    @JsonFormat(locale = "zh", pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date packageTime;

    @ApiModelProperty(value = "操作人")
    private String operationUser;

    @ApiModelProperty(value = "操作时间")
    private Date operationTime;

}
