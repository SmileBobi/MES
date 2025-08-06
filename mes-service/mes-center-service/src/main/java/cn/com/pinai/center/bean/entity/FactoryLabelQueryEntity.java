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

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FactoryLabelQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String customId;

    @Query(queryType = QueryType.LIKE)
    private String factoryMaterialNumber;

    @Query(queryType = QueryType.LIKE)
    private String packageCode;

    @Query(queryType = QueryType.LIKE)
    private String customMaterialNumber;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    @Query(queryType = QueryType.LIKE)
    private String productionLine;

    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    @Query(queryType = QueryType.LIKE)
    private String dc;

}
