package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "吸塑盒报工表新增入参")
public class BlisterBoxReceiveDataReq extends CommonRequest {

    @ApiModelProperty(value = "原材料批次")
    @NotBlank(message = "原材料批次不能为空")
    @NotNull(message = "原材料批次不能为空")
    private String rawMaterialBatch;

    @ApiModelProperty(value = "设备ID")
    @NotBlank(message = "设备ID不能为空")
    @NotNull(message = "设备ID不能为空")
    private String equipmentId;

    @ApiModelProperty(value = "电阻值上限")
    @NotNull(message = "电阻值上限不能为空")
    private Double resistanceUpperLimit;

    @ApiModelProperty(value = "电阻值下限")
    @NotNull(message = "电阻值下限不能为空")
    private Double resistanceLowerLimit;

    @ApiModelProperty(value = "电阻值")
    @NotNull(message = "电阻值不能为空")
    private Double resistance;

    @ApiModelProperty(value = "报工结果【1-OK;0-NG】")
    @NotNull(message = "报工结果不能为空")
    private Integer result;

    @Override
    public void checkInput() {
        super.checkInput();
        OkNgEnum enumByCode = OkNgEnum.getEnumByCode(this.result);
        Assert.notNull(enumByCode,ReportResponseCode.REPORT_RESULT_TYPE_ERROR,this.result);
    }
}