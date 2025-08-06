package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 生产线订单查询实体
 *
 * @author pinai
 * @date 2021/12/29
 */
@Data
public class ProductionOrderQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String orderId;

    @Query(queryType = QueryType.IN, field = "order_id")
    private List<String> orderIds;

    @Query(queryType = QueryType.LIKE)
    private String parentOrderId;

    @Query(queryType = QueryType.LIKE)
    private String status;

    @Query(queryType = QueryType.LIKE)
    private String closeStatus;

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(queryType = QueryType.LIKE)
    private String workCenterName;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "certificate_time", queryType = QueryType.BETWEEN)
    private List<Date> certificateTimeInterval;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeName;
}
