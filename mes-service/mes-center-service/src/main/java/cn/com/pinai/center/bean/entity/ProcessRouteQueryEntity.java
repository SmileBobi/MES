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
* @author 
* @since 2022-01-04 10:46:23
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcessRouteQueryEntity extends ObjectEntity {
    /**
     * 单据编号
     */
    @Query(queryType = QueryType.LIKE)
    private String code;

    /**
     * 工艺名称
     */
    @Query(queryType = QueryType.LIKE)
    private String name;

    /**
     * 物料编号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 物料名称
     */
    @Query(queryType = QueryType.LIKE)
    private String materialName;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    @Query(queryType = QueryType.EQ)
    private Integer status;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    /**
     * 创建用户
     */
    private String createNickname;

    /**
     * 创建时间
     */
    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}