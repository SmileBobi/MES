package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* cu标签
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class PreProcessOrderRelationQueryEntity extends ObjectEntity {


    /**
     * 订单ID
     */
    @Query
    private String orderId;

    /**
     * 前制程订单ID
     */
    @Query
    private String preProcessOrderId;



    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}