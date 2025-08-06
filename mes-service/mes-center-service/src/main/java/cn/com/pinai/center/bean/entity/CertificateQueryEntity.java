package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
* <p>
* 物料表
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CertificateQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料编码
     */
    @Query
    private String code;

    /**
     * 物料名称
     */
    @Query
    private String name;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    @Query
    private Integer billState;

    /**
     * 工程部审核人
     */
    @Query
    private String workProcessUser;

    /**
     * 工程部审核时间
     */
    @Query
    private LocalDateTime workProcessTime;

    /**
     * 工程部审核单据状态：1. 已审核   2. 未审核
     */
    @Query
    private Integer workBillState;

    /**
     * 品保部审核人
     */
    @Query
    private String qaProcessUser;

    /**
     * 品保部审核时间
     */
    @Query
    private LocalDateTime qaProcessTime;

    /**
     * 品保部审核单据状态：1. 已审核   2. 未审核
     */
    @Query
    private Integer qaBillState;

    /**
     * 文件数
     */
    @Query
    private Integer fileNum;

    /**
     * 审核时间
     */
    @Query
    private LocalDateTime processTime;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}