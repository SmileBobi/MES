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
 * 物料工序报工表
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialProduceReportQueryEntity extends ObjectEntity {

    /**
     * 物料工序报工ID
     */
    @Query(queryType = QueryType.LIKE_RIGHT)
    private String reportId;

    /**
     * 物料产品编码 / 产品序列号
     */
    @Query(queryType = QueryType.EQ)
    private String materialProductionCode;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE_RIGHT)
    private String materialCode;

    /**
     * 订单ID
     */
    @Query(queryType = QueryType.LIKE)
    private String orderId;

    /**
     * 设备ID
     */
    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    /**
     * 工序编码
     */
    @Query(queryType = QueryType.LIKE)
    private String procedureCode;

    /**
     * 操作类型【1-初判;2-复判】
     */
    @Query
    private String operationType;

    /**
     * 报工类型
     */
    @Query
    private String reportType;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeId;

    /**
     * 锁定状态【1-锁定;0-未锁定】
     */
    @Query
    private Integer reportLock;

    /**
     * 报工结果【1-OK;0-NG】
     */
    @Query
    private Integer result;

    @Query(field = "operation_time", queryType = QueryType.BETWEEN)
    private List<Date> operationTimeInterval;

    @Query(field = "update_time", queryType = QueryType.BETWEEN)
    private List<Date> updateTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;


    /**
     * 额外信息
     */
    @Query(queryType = QueryType.LIKE)
    private String extraInfo;

    @Query
    private String errorCode;

    @Query(field = "package_code",queryType = QueryType.LIKE)
    private String packageCode;

    @Query(field = "production_date", queryType = QueryType.BETWEEN)
    private List<Date> productionDateInterval;

    @Query(queryType = QueryType.LIKE)
    private String productionLineId;

    @Query
    private Integer newRecord;

    @Query(queryType = QueryType.LIKE)
    private String tcoLot;

}