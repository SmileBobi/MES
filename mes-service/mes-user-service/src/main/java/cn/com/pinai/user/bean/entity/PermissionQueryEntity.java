package cn.com.pinai.user.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 用户查询
 *
 * @author pinai
 * @date 2021/12/16
 */
@Data
public class PermissionQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String permissionId;

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.EQ)
    private Boolean status;

    @Query(queryType = QueryType.EQ)
    private String type;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
