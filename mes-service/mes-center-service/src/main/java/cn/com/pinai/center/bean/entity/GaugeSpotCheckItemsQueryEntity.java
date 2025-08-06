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
 * @author junhe
 * @since 2022-03-04 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeSpotCheckItemsQueryEntity extends ObjectEntity {

    /**
     * 治具点检项类别
     */
    @Query(queryType = QueryType.EQ)
    private Integer spotCheckType;

    /**
     * 保养项内容
     */
    @Query(queryType = QueryType.LIKE)
    private String content;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}