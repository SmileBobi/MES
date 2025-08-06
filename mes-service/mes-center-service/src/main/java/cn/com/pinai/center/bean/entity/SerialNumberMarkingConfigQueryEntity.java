package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* 喷码配置表
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class SerialNumberMarkingConfigQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(queryType = QueryType.LIKE)
    private String plainCode;

    @Query(queryType = QueryType.EQ)
    private Integer category;

    @Query(field = "update_user", queryType = QueryType.IN)
    private List<String> userIds;

    /**
     * 创建用户
     */
    private String createNickname;

    /**
     * 创建时间
     */
    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}