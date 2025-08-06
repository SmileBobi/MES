package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
* <p>
* 制程条件管制
* </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcessConditionControlRecordsQueryEntity extends ObjectEntity {


    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 订单ID
     */
    @Query(queryType = QueryType.LIKE)
    private String orderId;

    /**
     * 工序名称（管制内容）
     */
    @Query(queryType = QueryType.LIKE)
    private String workProcedureName;

    /**
     * 校验员
     */
    @Query(queryType = QueryType.LIKE)
    private String verifier;

    /**
     * 判定结果【1-OK;0-NG】
     */
    @Query(queryType = QueryType.EQ)
    private Integer result;

    /**
     * 最终判定结果【1-OK;0-NG】
     */
    @Query(queryType = QueryType.EQ)
    private Integer finalResult;

    /**
     * 校验时间
     */
    @Query(queryType = QueryType.EQ)
    private Date checkTime;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;


    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}