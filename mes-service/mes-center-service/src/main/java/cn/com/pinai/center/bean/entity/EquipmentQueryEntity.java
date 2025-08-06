package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 设备
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
public class EquipmentQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(queryType = QueryType.EQ)
    private String productionLineId;

    @Query(queryType = QueryType.IN, field = "production_line_id")
    private List<String> productionLineIds;

    @Query(queryType = QueryType.LIKE)
    private String productionLineName;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(queryType = QueryType.LIKE)
    private String createUser;
}
