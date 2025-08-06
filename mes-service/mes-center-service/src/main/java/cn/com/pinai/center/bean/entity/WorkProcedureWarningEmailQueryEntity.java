package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class WorkProcedureWarningEmailQueryEntity extends PageQueryEntity {
    @Query(queryType = QueryType.LIKE)
    private String emailUser;

    @Query(queryType = QueryType.LIKE)
    private String email;

    @Query(queryType = QueryType.LIKE)
    private String createUser;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(queryType = QueryType.EQ)
    private String type;
}
