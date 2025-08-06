package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(value = "拉力测试数据信息新增参数")
public class PullTestDataAddReq extends CommonRequest {

    @ApiModelProperty(value = "物料编码 / 料号", required = true)
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(value = "制造站别/工序", required = true)
    @NotBlank(message = "制造站别/工序不能为空")
    private String produceCode;

    @ApiModelProperty(value = "制造站别/工序")
    private String produce;

    @ApiModelProperty(value = "拉力标准")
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

    @ApiModelProperty(value = "测试值", required = true)
    private List<Double> testValues;
}
