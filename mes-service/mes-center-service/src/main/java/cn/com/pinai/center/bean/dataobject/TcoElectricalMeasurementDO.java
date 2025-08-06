package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @description TCO电测数据表
 * @date 2024/11/05
 * @author ljz
 */
@TableName(value = "t_electrical_measurement", autoResultMap = true)
@Data
public class TcoElectricalMeasurementDO extends BaseDO {
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 设备编号 */
    private String equipmentId;

    /** 设备名称 */
    private String equipmentName;

    /** 产线编号 */
    private String productionLineId;

    /** 产线名称 */
    private String productionLineName;

    /** 机种id */
    private String machineTypeId;

    /** 机种名称 */
    private String machineTypeName;

    /** 电阻上限 */
    private Double resistanceUpperLimit;

    /** 电阻下限 */
    private Double resistanceLowerLimit;

    /**
     * 电阻值
     */
    private Double resistanceValue;

    /** 班次 */
    private String classes;

    /** 结果【1-OK;0-NG】 */
    private Integer result;

}
