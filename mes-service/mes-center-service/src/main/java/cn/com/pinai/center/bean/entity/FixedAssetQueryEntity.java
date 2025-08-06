package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
* <p>
* 固定资产表
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class FixedAssetQueryEntity extends ObjectEntity {


    /**
     * 资产类别
     */
    @Query(queryType = QueryType.LIKE)
    private String type;

    /**
     * 标签号
     */
    @Query(queryType = QueryType.LIKE)
    private String tagNum;

    /**
     * 资产名称
     */
    @Query(queryType = QueryType.LIKE)
    private String name;

    /**
     * 描述
     */
    @Query(queryType = QueryType.LIKE)
    private String description;

    /**
     * 管理部门
     */
    @Query(queryType = QueryType.LIKE)
    private String department;

    /**
     * 启用时间
     */
    @Query(field = "enable_date", queryType = QueryType.BETWEEN)
    private List<LocalDate> enableDate;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}