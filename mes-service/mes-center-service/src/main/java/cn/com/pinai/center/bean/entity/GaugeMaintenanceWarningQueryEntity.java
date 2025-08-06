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
 * 冶具维修预警
 * </p>
 *
 * @author junhe
 * @since 2022-08-24 09:51:48
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeMaintenanceWarningQueryEntity extends ObjectEntity {


    /**
     * 设备编码
     */
    @Query
    private String gaugeCode;

    /**
     * 设备编码列表
     */
    @Query(field = "gauge_code", queryType = QueryType.IN)
    private List<String> gaugeCodes;

    /**
     * 设备名称
     */
    @Query
    private String gaugeName;

    /**
     * 预警状态
     */
    @Query
    private Integer status;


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