package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "拉力测试数据信息")
public class PullTestDataOutInfo extends CommonOutput {

    private Long id;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "制造站别/工序编码")
    private String produceCode;

    @ApiModelProperty(value = "制造站别/工序")
    private String produce;

    @ApiModelProperty(value = "拉力标准")
    private String standard;

    @ApiModelProperty(value = "标准名称")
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

    @ApiModelProperty(value = "测试值")
    private Double testValue;

    @ApiModelProperty(value = "最大值")
    private Double maxValue;

    @ApiModelProperty(value = "最小值")
    private Double minValue;

    @ApiModelProperty(value = "求和值")
    private Double sumValue;

    @ApiModelProperty(value = "平均值")
    private Double averageValue;

    @ApiModelProperty(value = "最大值与最小值的差值")
    private Double rValue;

    @ApiModelProperty(value = "日期")
    private Date dateStr;

    @ApiModelProperty(value = "时间")
    private String timeStr;

    @ApiModelProperty(value = "类别")
    private String category;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;
}
