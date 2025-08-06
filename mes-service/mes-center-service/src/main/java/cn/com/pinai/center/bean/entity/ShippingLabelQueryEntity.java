package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * pda出货标签追溯查询实体
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class ShippingLabelQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String customId;

    @Query(queryType = QueryType.LIKE)
    private String factoryCode;

    @Query(queryType = QueryType.LIKE)
    private String customCode;

    @Query(queryType = QueryType.LIKE)
    private String customMaterialCode;

    @Query(queryType = QueryType.LIKE)
    private String customBatchCode;

    @Query(queryType = QueryType.LIKE)
    private String reelCode;

    @Query(queryType = QueryType.EQ)
    private String type;

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;
}
