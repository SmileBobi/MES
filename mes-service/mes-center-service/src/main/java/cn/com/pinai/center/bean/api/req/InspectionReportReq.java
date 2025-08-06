package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "总检报工入参")
public class InspectionReportReq extends CommonRequest {

    @ApiModelProperty(value = "操作类型", required = true)
    @NotBlank(message = "操作类型不能为空")
    private String operationType;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "序列号", required = true)
    @NotBlank(message = "序列号不能为空")
    @NotNull(message = "序列号不能为空")
    private String materialProductionCode;

    @ApiModelProperty(value = "报工结果", required = true)
    @NotNull(message = "报工结果不能为空")
    private Integer result;

    @ApiModelProperty(value = "报工类型", required = true)
    @NotBlank(message = "报工类型不能为空")
    private String reportType = ReportTypeEnum.INSPECTION.getType();

    @ApiModelProperty(value = "异常原因编码")
    private String errorCode;

    @Override
    public void checkInput() {
        super.checkInput();
        CCDOperationTypeEnum enumByType = CCDOperationTypeEnum.getEnumByType(this.operationType);
        Assert.notNull(enumByType, ReportResponseCode.INSPECTION_OPERATION_TYPE_ERROR, this.operationType);
    }
}
