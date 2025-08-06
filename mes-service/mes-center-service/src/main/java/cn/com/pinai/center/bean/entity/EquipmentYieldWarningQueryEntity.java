package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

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
public class EquipmentYieldWarningQueryEntity extends ObjectEntity {

    /**
     * 预警编码
     */
    @Query
    private String warningId;

    /**
     * 设备编码
     */
    @Query
    private String equipmentId;

    /**
     * 设备编码列表
     */
    @Query(field = "equipment_id", queryType = QueryType.IN)
    private List<String> equipmentIds;

    /**
     * 设备名称
     */
    @Query
    private String equipmentName;

    /**
     * 良率下限
     */
    @Query
    private Integer yieldLimit;

    /**
     * 当前良率
     */
    @Query
    private Integer currentYield;

    /**
     * 设备报工类型
     */
    @Query
    private String reportType;

    /**
     * 预警时间
     */
    @Query
    private Date warningTime;

    /**
     * 预警时间区间
     */
    @Query(field = "warning_time", queryType = QueryType.BETWEEN)
    private List<Date> warningTimeInterval;

}