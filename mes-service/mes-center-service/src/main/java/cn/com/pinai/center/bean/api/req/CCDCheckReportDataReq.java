package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("校验报工请求")
public class CCDCheckReportDataReq extends CommonRequest {

    @ApiModelProperty(value = "操作类型")
    @NotBlank(message = "操作类型不能为空")
    @NotNull
    private String operationType;

    @ApiModelProperty(value = "报工类型")
    @NotBlank(message = "报工类型不能为空")
    @NotNull
    private String reportType;

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    @NotNull
    private String equipment;

    @ApiModelProperty(value = "序列号")
    @NotBlank(message = "序列号不能为空")
    @NotNull
    private String sequence;

    @ApiModelProperty(value = "报工总次数")
    private Integer reportCount;

    @Override
    public void checkInput() {
        super.checkInput();
        CCDOperationTypeEnum enumByType = CCDOperationTypeEnum.getEnumByType(this.operationType);
        Assert.notNull(enumByType, ReportResponseCode.CCD_OPERATION_TYPE_ERROR, this.operationType);
        ReportTypeEnum reportTypeEnum = ReportTypeEnum.getEnumByType(this.reportType);
        Assert.notNull(reportTypeEnum, ReportResponseCode.REPORT_TYPE_ERROR, this.reportType);
    }
}


