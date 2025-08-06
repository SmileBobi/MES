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
* 3514线焊接前报工明细表
* </p>
*
* @author pinai
* @since 2024-04-17 14:28:59
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class WeldBeforeReportQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料产品编码 / 产品序列号
     */
    @Query
    private String materialProductionCode;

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
     * 治具编号
     */
    @Query
    private String gaugeCode;

    /**
     * 治具名称
     */
    @Query
    private String gaugeName;

    /**
     * 点位信息
     */
    @Query
    private Integer pointInfo;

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
     * 原材料批次号
     */
    @Query
    private String tcoLot;

    /**
     * 摆放位置
     */
    @Query
    private String position;

    /**
     * 总点位数
     */
    @Query
    private Integer pointsNum;

    /**
     * 操作人
     */
    @Query
    private String operationUser;

    /**
     * 操作时间
     */
    @Query
    private Date operationTime;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}