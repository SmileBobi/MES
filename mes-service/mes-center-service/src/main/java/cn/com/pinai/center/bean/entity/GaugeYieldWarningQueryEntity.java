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
 * 冶具良率预警
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeYieldWarningQueryEntity extends ObjectEntity {

    /**
     * 预警编码
     */
    @Query
    private String warningId;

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