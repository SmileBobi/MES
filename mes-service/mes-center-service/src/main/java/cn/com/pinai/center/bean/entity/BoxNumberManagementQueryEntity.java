package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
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
public class BoxNumberManagementQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String boxNumber;

    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(queryType = QueryType.LIKE)
    private Integer daysAllowed;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "update_time", queryType = QueryType.BETWEEN)
    private List<Date> updateTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(queryType = QueryType.EQ)
    private String isLock;
}
