package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "压合报工入参")
public class PressFitReportReq extends CommonRequest {

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "序列号", required = true)
    private String materialProductionCode;

    @ApiModelProperty(value = "报工结果", required = true)
    @NotNull(message = "报工结果不能为空")
    private Integer result;

    @ApiModelProperty(value = "报工类型", required = true)
    @NotBlank(message = "报工类型不能为空")
    private String reportType = ReportTypeEnum.PRESS.getType();

    @Override
    public void checkInput() {
        super.checkInput();
    }
}
