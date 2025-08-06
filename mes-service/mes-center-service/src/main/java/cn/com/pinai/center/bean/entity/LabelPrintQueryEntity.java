package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * TCO标签打印查询实体
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class LabelPrintQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String batchCode;

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(queryType = QueryType.EQ)
    private Integer count;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(queryType = QueryType.EQ)
    private Date addTime;
}
