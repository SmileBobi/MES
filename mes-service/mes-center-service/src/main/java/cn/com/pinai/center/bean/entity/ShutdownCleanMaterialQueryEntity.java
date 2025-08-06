package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * TCO投料查询实体
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class ShutdownCleanMaterialQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String productionLineName;

    @Query(queryType = QueryType.LIKE)
    private String equipmentName;

    @Query(queryType = QueryType.LIKE)
    private String finishedProductMaterialCode;

    @Query(queryType = QueryType.LIKE)
    private String shipmentItemNo;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;
}
