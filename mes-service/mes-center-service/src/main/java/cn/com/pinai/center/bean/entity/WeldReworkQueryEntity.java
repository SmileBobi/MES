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
 * 焊接返工表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class WeldReworkQueryEntity extends ObjectEntity {

    /**
     * 产品序列号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialProductionCode;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 替换DC
     */
    @Query(queryType = QueryType.LIKE)
    private String replaceDc;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

}