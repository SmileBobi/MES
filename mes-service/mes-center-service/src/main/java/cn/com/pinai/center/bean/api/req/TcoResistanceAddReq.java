package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.BasicDataResponseCode;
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
 * @description TCO电测阻值规则新增参数
 * @date 2024/11/04
 * @author ljz
 */
@Data
@ApiModel(value = "TCO电测阻值规则新增参数")
public class TcoResistanceAddReq extends CommonRequest {
    @ApiModelProperty(value = "机种名称", required = true)
    @NotBlank(message = "机种名称不能为空")
    private String machineTypeName;

    @ApiModelProperty(value = "电阻上限", required = true)
    @NotNull(message = "电阻上限不能为空")
    private Double resistanceUpperLimit;

    @ApiModelProperty(value = "电阻下限", required = true)
    @NotNull(message = "电阻下限不能为空")
    private Double resistanceLowerLimit;

    @Override
    public void checkInput() {
        super.checkInput();
        Assert.isTrue(RegularHelper.checkTwoDecimal(resistanceUpperLimit.toString()), ReportResponseCode.UPPER_LIMIT_ERROR);
        Assert.isTrue(RegularHelper.checkTwoDecimal(resistanceLowerLimit.toString()), ReportResponseCode.LOWER_LIMIT_ERROR);
        // 验证下限不可以大于上限
        Assert.isFalse(Double.compare(resistanceLowerLimit, resistanceUpperLimit) > 0, BasicDataResponseCode.LOWER_LIMIT_NOT_GREATER_THAN_UPPER_LIMIT);
    }
}
