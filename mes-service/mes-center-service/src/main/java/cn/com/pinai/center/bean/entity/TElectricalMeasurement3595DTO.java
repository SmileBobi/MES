package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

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
public class TElectricalMeasurement3595DTO implements Serializable
{

    /** 设备编号 */
    @ApiModelProperty(name = "equipmentId" , value = "设备编号")
    private String equipmentId;

    /** 电阻上限 */
    @ApiModelProperty(name = "resistanceUpperLimit1" , value = "电阻上限1")
    private BigDecimal resistanceUpperLimit1;

    /** 电阻下限 */
    @ApiModelProperty(name = "resistanceLowerLimit1" , value = "电阻下限1")
    private BigDecimal resistanceLowerLimit1;

    /** 电阻上限 */
    @ApiModelProperty(name = "resistanceUpperLimit2" , value = "电阻上限2")
    private BigDecimal resistanceUpperLimit2;

    /** 电阻下限 */
    @ApiModelProperty(name = "resistanceLowerLimit2" , value = "电阻下限2")
    private BigDecimal resistanceLowerLimit2;

    /** 电阻值 */
    @ApiModelProperty(name = "resistanceValue1" , value = "电阻值1")
    private BigDecimal resistanceValue1;

    /** 电阻值 */
    @ApiModelProperty(name = "resistanceValue2" , value = "电阻值2")
    private BigDecimal resistanceValue2;

    /** 结果【1-OK;0-NG】 */
    @ApiModelProperty(name = "result" , value = "结果【1-OK;0-NG】")
    private Integer result;
}
