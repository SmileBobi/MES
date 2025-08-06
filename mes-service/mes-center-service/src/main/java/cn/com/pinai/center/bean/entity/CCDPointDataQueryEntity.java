package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class CCDPointDataQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.EQ)
    private String id;

    @Query(queryType = QueryType.LIKE)
    private String orderId;

    @Query(queryType = QueryType.LIKE)
    private String materialProductionCode;

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}
