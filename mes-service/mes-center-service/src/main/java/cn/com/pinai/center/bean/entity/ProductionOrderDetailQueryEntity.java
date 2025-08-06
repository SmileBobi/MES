package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;

import java.util.Date;
import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 订单产品明细表
 * </p>
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductionOrderDetailQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料编码 / 料号
     */
    @Query
    private String materialCode;

    /**
     * 订单ID
     */
    @Query
    private String orderId;

    /**
     * 工序编码
     */
    @Query
    private String procedureCode;

    /**
     * 工序名称
     */
    @Query
    private String procedureName;

    /**
     * 计划数量
     */
    @Query
    private Integer plannedQuantity;

    @Query
    private Integer ngQuantity;

    @Query
    private Integer okQuantity;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}