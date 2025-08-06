package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* 外形校验记录表
* </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class AppearanceCheckQueryEntity extends ObjectEntity {

    /**
     * 订单ID
     */
    @Query(queryType = QueryType.LIKE)
    private String orderId;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 设备ID
     */
    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    /**
     * 治具编号
     */
    @Query(queryType = QueryType.LIKE)
    private String gaugeCode;

    /**
     * 贴膜周转标签
     */
    @Query(queryType = QueryType.LIKE)
    private String filmTurnoverLabel;

    /**
     * 贴膜周转标签2
     */
    @Query(queryType = QueryType.LIKE)
    private String filmTurnoverLabel2;

    /**
     * 贴膜周转标签3
     */
    @Query(queryType = QueryType.LIKE)
    private String filmTurnoverLabel3;

    /**
     * 贴膜周转标签4
     */
    @Query(queryType = QueryType.LIKE)
    private String filmTurnoverLabel4;

    /**
     * 周转标签
     */
    @Query(queryType = QueryType.LIKE)
    private String turnoverLabel;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}