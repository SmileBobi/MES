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
public class StationYieldWarningQueryEntity extends ObjectEntity {

    /**
     * 工站名称
     */
    @Query(queryType = QueryType.LIKE)
    private String stationName;

    /**
     * 统计时间区间
     */
    @Query(field = "statistics_time", queryType = QueryType.BETWEEN)
    private List<Date> statisticsTimeInterval;

}