package cn.com.pinai.user.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class RoleQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String roleId;

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.EQ)
    private Boolean enableState;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
