package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 生产异常原因表
* </p>
*
* @author linpl
* @since 2022-04-21 14:53:46
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductionErrorQueryEntity extends ObjectEntity {
    /**
     * 单据编码
     */
    @Query(queryType = QueryType.LIKE)
    private String errorCode;

    @Query(field = "error_code", queryType = QueryType.IN)
    private List<String> errorCodes;

    /**
     * 异常原因
     */
    @Query(queryType = QueryType.LIKE)
    private String errorReason;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    @Query(queryType = QueryType.EQ)
    private Integer status;

    /**
     * 审核用户
     */
    @Query
    private String checkUser;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}