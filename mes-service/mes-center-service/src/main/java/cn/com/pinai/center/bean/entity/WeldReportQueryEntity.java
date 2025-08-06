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
* 
* </p>
*
* @author linpl
* @since 2022-01-15 10:50:23
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class WeldReportQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料工序报工ID
     */
    @Query
    private String reportId;

    /**
     * 工序编码
     */
    @Query
    private String procedureCode;

    /**
     * 产品序列号
     */
    @Query
    private String productionCode;

    /**
     * 订单编号
     */
    @Query
    private String orderId;

    /**
     * 物料名称
     */
    @Query
    private String materialName;

    /**
     * 物料编号
     */
    @Query
    private String materialCode;

    /**
     * 设备编号
     */
    @Query
    private String equipmentId;

    /**
     * 设备名称
     */
    @Query
    private String equipmentName;

    /**
     * 报工结果
     */
    @Query
    private Integer result;

    /**
     * 报工类型
     */
    @Query
    private String reportType;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}