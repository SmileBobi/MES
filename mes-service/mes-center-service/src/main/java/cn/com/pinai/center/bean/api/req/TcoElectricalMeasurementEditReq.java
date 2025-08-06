package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.RegularHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @description TCO电测数据修改参数
 * @date 2024/11/05
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测数据修改参数")
public class TcoElectricalMeasurementEditReq extends CommonRequest {
    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "设备编号不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "电阻值", required = true)
    @NotNull(message = "电阻值不能为空")
    private Double resistanceValue;

    @Override
    public void checkInput() {
        super.checkInput();
        Assert.isTrue(RegularHelper.checkTwoDecimal(resistanceValue.toString()), ReportResponseCode.VALUE_LIMIT_ERROR);
    }
}
