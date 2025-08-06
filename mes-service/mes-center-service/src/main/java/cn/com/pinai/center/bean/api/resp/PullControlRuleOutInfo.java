package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
@ApiModel(value = "拉力管控规则信息")
public class PullControlRuleOutInfo extends CommonOutput {

    private Long id;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "制造站别/工序")
    private String produce;

    @ApiModelProperty(value = "制造站别/工序编码")
    private String produceCode;

    @ApiModelProperty(value = "拉力标准")
    private String standard;

    @NotBlank(message = "标准名称不能为空")
    private String standardName;

    @ApiModelProperty(value = "规格")
    private Double norms;

    @ApiModelProperty(value = "规格上限")
    private Double normsUpperLimit;

    @ApiModelProperty(value = "规格中心")
    private Double normsCore;

    @ApiModelProperty(value = "规格下限")
    private Double normsLowerLimit;

    @ApiModelProperty(value = "生产单位")
    private String productionUnit;

    @ApiModelProperty(value = "机器编号")
    private String machineNumber;

    @ApiModelProperty(value = "检验员")
    private String inspector;

    @ApiModelProperty(value = "抽样数量")
    private Integer samplingQuantity;

    @ApiModelProperty(value = "点位数")
    private Integer pointNumber;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

}
