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
 * @description TCO治具与机种关联查询实体
 * @date 2024/11/18
 * @author ljz
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TcoGaugeMachineQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String gaugeCode;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeName;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
