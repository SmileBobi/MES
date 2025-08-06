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
public class UserQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String userId;

    @Query(queryType = QueryType.IN, field = "user_id")
    private List<String> userIds;

    @Query(queryType = QueryType.LIKE)
    private String nickname;

    @Query(queryType = QueryType.LIKE)
    private String phone;

    @Query(queryType = QueryType.LIKE)
    private String email;

    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;
}
