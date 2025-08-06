package cn.com.pinai.center.bean.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;

/**
 * 3595电测数据对象 t_electrical_measurement_3595
 * @author pinai
 * @date 2025-04-25
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_electrical_measurement_3595")
public class TElectricalMeasurement3595 implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty(name = "id" , value = "主键")
    private Long id;

    /** 设备编号 */
    @ApiModelProperty(name = "equipmentId" , value = "设备编号")
    private String equipmentId;

    /** 设备名称 */
    @ApiModelProperty(name = "equipmentName" , value = "设备名称")
    private String equipmentName;

    /** 产线编号 */
    @ApiModelProperty(name = "productionLineId" , value = "产线编号")
    private String productionLineId;

    /** 产线名称 */
    @ApiModelProperty(name = "productionLineName" , value = "产线名称")
    private String productionLineName;

    /** 机种id */
    @ApiModelProperty(name = "machineTypeId" , value = "机种id")
    private String machineTypeId;

    /** 机种名称 */
    @ApiModelProperty(name = "machineTypeName" , value = "机种名称")
    private String machineTypeName;

    /** 电阻上限 */
    @ApiModelProperty(name = "resistanceUpperLimit1" , value = "电阻1上限")
    private BigDecimal resistanceUpperLimit1;

    /** 电阻下限 */
    @ApiModelProperty(name = "resistanceLowerLimit1" , value = "电阻1下限")
    private BigDecimal resistanceLowerLimit1;

    /** 电阻值 */
    @ApiModelProperty(name = "resistanceValue1" , value = "电阻值")
    private BigDecimal resistanceValue1;

    /** 电阻上限 */
    @ApiModelProperty(name = "resistanceUpperLimit2" , value = "电阻2上限")
    private BigDecimal resistanceUpperLimit2;

    /** 电阻下限 */
    @ApiModelProperty(name = "resistanceLowerLimit1" , value = "电阻2下限")
    private BigDecimal resistanceLowerLimit2;
    /** 电阻值 */
    @ApiModelProperty(name = "resistanceValue2" , value = "电阻值")
    private BigDecimal resistanceValue2;

    /** 结果【1-OK;0-NG】 */
    @ApiModelProperty(name = "result" , value = "结果【1-OK;0-NG】")
    private Integer result;

    /** 创建人 */
    @ApiModelProperty(name = "createUser" , value = "创建人")
    private String createUser;

    /** 更新人 */
    @ApiModelProperty(name = "updateUser" , value = "更新人")
    private String updateUser;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT)
    @ApiModelProperty(name = "createTime" , value = "创建时间",hidden=true)
    private Date createTime;

    /** 更新时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT_UPDATE)
    @ApiModelProperty(name = "updateTime" , value = "更新时间",hidden=true)
    private Date updateTime;

    /** 删除标识 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "deleted" , value = "删除标识")
    private Date deleted;


}
