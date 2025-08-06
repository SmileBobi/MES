package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * TCO料号型号关联查询实体
 *
 * @author ljzhong
 * @date 2022/09/29
 */
@Data
public class TcoFeedingRelationQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(queryType = QueryType.LIKE)
    private String model;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;
}
