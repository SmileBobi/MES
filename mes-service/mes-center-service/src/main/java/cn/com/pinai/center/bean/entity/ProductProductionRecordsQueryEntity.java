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
 * 产品生产记录表
 * </p>
 *
 * @author qek
 * @since 2022-03-15 14:23:26
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductProductionRecordsQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料产品编码
     */
    @Query
    private String materialProductCode;

    /**
     * 物料编码
     */
    @Query
    private String materialCode;

    /**
     * 订单ID
     */
    @Query
    private String orderId;

    /**
     * 机种编号
     */
    @Query
    private String machineTypeId;

    /**
     * 机种名称
     */
    @Query
    private String machineTypeName;

    /**
     * 产品开始时间
     */
    @Query(field = "start_time", queryType = QueryType.BETWEEN)
    private Date startTime;

    /**
     * 产品结束时间
     */
    @Query(field = "end_time", queryType = QueryType.BETWEEN)
    private Date endTime;

    @Query(field = "end_time", queryType = QueryType.BETWEEN)
    private List<Date> completeTimeInterval;

}