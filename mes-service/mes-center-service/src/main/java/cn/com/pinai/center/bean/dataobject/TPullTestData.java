package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;

/**
 * 拉力测试数据对象 t_pull_test_data
 * @author pinai
 * @date 2024-05-23
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_pull_test_data")
public class TPullTestData implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.AUTO)
    @NotNull(message = "ID不能为空")
    @ApiModelProperty(name = "id" , value = "主键")
    private Long id;

    /** 物料编码 / 料号 */
    @ApiModelProperty(name = "materialCode" , value = "物料编码 / 料号")
    @NotBlank(message = "物料编码 / 料号不能为空")
    private String materialCode;

    /** 制造站别/工序 */
    @ApiModelProperty(name = "produce" , value = "制造站别/工序")
    @NotBlank(message = "制造站别/工序不能为空")
    private String produce;

    /** 拉力标准 */
    @ApiModelProperty(name = "standard" , value = "拉力标准")
    @NotBlank(message = "拉力标准不能为空")
    private String standard;

    /** 标准名称 */
    @ApiModelProperty(name = "standardName" , value = "标准名称")
    @NotBlank(message = "标准名称不能为空")
    private String standardName;

    /** 规格 */
    @ApiModelProperty(name = "norms" , value = "规格")
    @NotNull(message = "规格不能为空")
    private BigDecimal norms;

    /** 规格上限 */
    @ApiModelProperty(name = "normsUpperLimit" , value = "规格上限")
    @NotNull(message = "规格上限不能为空")
    private BigDecimal normsUpperLimit;

    /** 规格中心 */
    @ApiModelProperty(name = "normsCore" , value = "规格中心")
    @NotNull(message = "规格中心不能为空")
    private BigDecimal normsCore;

    /** 规格下限 */
    @ApiModelProperty(name = "normsLowerLimit" , value = "规格下限")
    @NotNull(message = "规格下限不能为空")
    private BigDecimal normsLowerLimit;

    /** 生产单位 */
    @ApiModelProperty(name = "productionUnit" , value = "生产单位")
    @NotBlank(message = "生产单位不能为空")
    private String productionUnit;

    /** 机器编号 */
    @ApiModelProperty(name = "machineNumber" , value = "机器编号")
    @NotBlank(message = "机器编号不能为空")
    private String machineNumber;

    /** 检验员 */
    @ApiModelProperty(name = "inspector" , value = "检验员")
    @NotBlank(message = "检验员不能为空")
    private String inspector;

    /** 抽样数量 */
    @ApiModelProperty(name = "samplingQuantity" , value = "抽样数量")
    @NotNull(message = "抽样数量不能为空")
    private Long samplingQuantity;

    /** 点位数 */
    @ApiModelProperty(name = "pointNumber" , value = "点位数")
    private Long pointNumber;

    /** 测试值 */
    @ApiModelProperty(name = "testValue" , value = "测试值")
    @NotNull(message = "测试值不能为空")
    private BigDecimal testValue;

    /** 最大值 */
    @ApiModelProperty(name = "maxValue" , value = "最大值")
    @NotNull(message = "最大值不能为空")
    private BigDecimal maxValue;

    /** 最小值 */
    @ApiModelProperty(name = "minValue" , value = "最小值")
    @NotNull(message = "最小值不能为空")
    private BigDecimal minValue;

    /** 求和值 */
    @ApiModelProperty(name = "sumValue" , value = "求和值")
    @NotNull(message = "求和值不能为空")
    private BigDecimal sumValue;

    /** 平均值 */
    @ApiModelProperty(name = "averageValue" , value = "平均值")
    @NotNull(message = "平均值不能为空")
    private BigDecimal averageValue;

    /** 最大值与最小值的差值 */
    @ApiModelProperty(name = "rValue" , value = "最大值与最小值的差值")
    @NotNull(message = "最大值与最小值的差值不能为空")
    private BigDecimal rValue;

    /** 日期 */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty(name = "dateStr" , value = "日期")
    private Date dateStr;

    /** 时间 */
    @ApiModelProperty(name = "timeStr" , value = "时间")
    private String timeStr;

    /** 创建用户 */
    @ApiModelProperty(name = "createUser" , value = "创建用户")
    private String createUser;

    /** 更新用户 */
    @ApiModelProperty(name = "updateUser" , value = "更新用户")
    private String updateUser;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT)
    @ApiModelProperty(name = "createTime" , value = "创建时间",hidden=true)
    private Date createTime;

    /** 修改时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT_UPDATE)
    @ApiModelProperty(name = "updateTime" , value = "修改时间",hidden=true)
    private Date updateTime;

    /** 删除标识 */
    @TableLogic
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "deleted" , value = "删除标识")
    private Date deleted;

    /** 类别 */
    @ApiModelProperty(name = "category" , value = "类别")
    private String category;


}
