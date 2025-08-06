package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
* <p>
* 设备良率预警
* </p>
*
* @author linpl
* @since 2022-02-22 09:51:48
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class EquipmentYieldWarningEntity extends ObjectEntity {


    private Integer id;

    /**
     * 预警编码
     */
    private String warningId;

    /**
     * 设备编码
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 良率下限
     */
    private Integer yieldLimit;

    /**
     * 当前良率
     */
    private Integer currentYield;

    /**
     * 当前OK数量
     */
    private Integer currentOkCount;

    /**
     * 当前NG数量
     */
    private Integer currentNgCount;

    /**
     * 设备报工类型
     */
    private String reportType;

    /**
     * 预警时间
     */
    private Date warningTime;

}