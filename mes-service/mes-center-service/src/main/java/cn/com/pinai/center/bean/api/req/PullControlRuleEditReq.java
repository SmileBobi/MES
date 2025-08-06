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

@Data
@ApiModel(value = "拉力管控规则信息")
public class PullControlRuleEditReq extends CommonRequest {

    private Long id;

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "制造站别/工序", required = true)
    @NotBlank(message = "制造站别/工序不能为空")
    private String produceCode;

    @ApiModelProperty(value = "拉力标准", required = true)
    @NotBlank(message = "拉力标准不能为空")
    private String standard;

    @ApiModelProperty(value = "标准名称", required = true)
    @NotBlank(message = "标准名称不能为空")
    private String standardName;

    @ApiModelProperty(value = "规格", required = true)
    @NotNull(message = "规格不能为空")
    private Double norms;

    @ApiModelProperty(value = "规格上限", required = true)
    @NotNull(message = "规格上限不能为空")
    private Double normsUpperLimit;

    @ApiModelProperty(value = "规格中心", required = true)
    @NotNull(message = "规格中心不能为空")
    private Double normsCore;

    @ApiModelProperty(value = "规格下限", required = true)
    @NotNull(message = "规格下限不能为空")
    private Double normsLowerLimit;

    @ApiModelProperty(value = "生产单位", required = true)
    @NotBlank(message = "生产单位不能为空")
    private String productionUnit;

    @ApiModelProperty(value = "机器编号")
    private String machineNumber;

    @ApiModelProperty(value = "检验员")
    private String inspector;

    @ApiModelProperty(value = "抽样数量", required = true)
    @NotNull(message = "抽样数量不能为空")
    private Integer samplingQuantity;

    @ApiModelProperty(value = "点位数", required = true)
    @NotNull(message = "点位数不能为空")
    private Integer pointNumber;

    @Override
    public void checkInput() {
        super.checkInput();
        Assert.isTrue(RegularHelper.checkFourDecimal(norms.toString()), ReportResponseCode.NORMS_ERROR);
        Assert.isTrue(RegularHelper.checkFourDecimal(normsUpperLimit.toString()), ReportResponseCode.NORM_SUPPER_LIMIT_ERROR);
        Assert.isTrue(RegularHelper.checkFourDecimal(normsCore.toString()), ReportResponseCode.NORMS_CORE_ERROR);
        Assert.isTrue(RegularHelper.checkFourDecimal(normsLowerLimit.toString()), ReportResponseCode.NORMS_LOWER_LIMIT_ERROR);
    }
}
