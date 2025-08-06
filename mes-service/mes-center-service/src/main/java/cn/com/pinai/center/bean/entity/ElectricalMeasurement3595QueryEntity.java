package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * @description TCO电测数据查询实体
 * @date 2024/11/05
 * @author ljz
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ElectricalMeasurement3595QueryEntity extends ObjectEntity {
    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    @Query(queryType = QueryType.LIKE)
    private String equipmentName;

    @Query(queryType = QueryType.LIKE)
    private String productionLineId;

    @Query(queryType = QueryType.LIKE)
    private String productionLineName;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeId;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeName;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(queryType = QueryType.EQ)
    private Integer result;
}
