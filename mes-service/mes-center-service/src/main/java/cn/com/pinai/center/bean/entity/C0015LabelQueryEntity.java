package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * C0001标签记录查询实体
 *
 * @author ljzhong
 */
@Data
public class C0015LabelQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.EQ)
    private String labelType;

    @Query(queryType = QueryType.LIKE)
    private String batchNumber;

    @Query(queryType = QueryType.LIKE)
    private String factoryMaterialNumber;

    @Query(queryType = QueryType.LIKE)
    private String customMaterialNumber;

    @Query(queryType = QueryType.LIKE)
    private String poNo;

    @Query(field = "label_date", queryType = QueryType.BETWEEN)
    private List<Date> labelDateInterval;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createUserName;

}
