package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.user.enums.LaserReportTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "激光焊接报工入参")
public class LaserReportReq extends CommonRequest {
    @ApiModelProperty(value = "报工类型", required = true)
    @NotBlank(message = "初始化类型不能为空")
    private String laserReportType;

//    @ApiModelProperty(value = "订单编号", required = true)
//    @NotBlank(message = "订单编号不能为空")
//    private String orderId;
//
//    @ApiModelProperty(value = "物料编号", required = true)
//    @NotBlank(message = "物料编号不能为空")
//    private String materialCode;

    @ApiModelProperty(value = "磨具编号", required = true)
    private String abrasivesCode;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "序列号", required = true)
    private String materialProductionCode;

    @ApiModelProperty(value = "报工结果", required = true)
    @NotNull(message = "报工结果不能为空")
    private Integer result = OkNgEnum.OK.getCode();

    @ApiModelProperty(value = "报工类型", required = true)
    @NotBlank(message = "报工类型不能为空")
    private String reportType = ReportTypeEnum.LASER.getType();

    @Override
    public void checkInput() {
        super.checkInput();
        LaserReportTypeEnum enumByType = LaserReportTypeEnum.getEnumByType(this.laserReportType);
        Assert.notNull(enumByType, ReportResponseCode.REPORT_TYPE_ERROR, this.laserReportType);
    }
}
