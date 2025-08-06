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
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeQueryEntity extends ObjectEntity {

    /**
     * 治具编号
     */
    @Query(queryType = QueryType.LIKE)
    private String gaugeCode;

    /**
     * 治具名称
     */
    @Query(queryType = QueryType.LIKE)
    private String gaugeName;

    /**
     * 治具状态：1 正常 2 保养中
     */
    @Query
    private Integer gaugeStatus;

    /**
     * 单据状态:已审核、未审核
     */
    @Query
    private Integer status;

    /**
     * 治具类别：1 报工治具、2 非报工治具
     */
    @Query
    private String gaugeType;


    /**
     * 治/模具类别：1 治具、2 模具
     */
    @Query(queryType = QueryType.EQ)
    private String category;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}