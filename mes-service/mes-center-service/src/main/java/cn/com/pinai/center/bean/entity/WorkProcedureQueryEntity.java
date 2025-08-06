package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class WorkProcedureQueryEntity extends PageQueryEntity {
    @Query(queryType = QueryType.LIKE)
    private String code;

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(queryType = QueryType.LIKE)
    private String createUser;

    @Query(queryType = QueryType.EQ)
    private Integer warningProcedure;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
