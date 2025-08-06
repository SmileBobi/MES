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
 * 扫码报工表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ScanCodeReportQueryEntity extends ObjectEntity {

    /**
     * 工单号
     */
    @Query(queryType = QueryType.LIKE)
    private String orderId;

    /**
     * 物料产品编码 / 产品序列号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialProductionCode;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 箱号
     */
    @Query(queryType = QueryType.LIKE)
    private String packageCode;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    @Query(queryType = QueryType.EQ)
    private Integer unbindSign;

    @Query(field = "operation_time", queryType = QueryType.BETWEEN)
    private List<Date> operationTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}