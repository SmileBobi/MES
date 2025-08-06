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
* 料号与磨具关系表
* </p>
*
* @author pinai
* @since 2024-06-21 10:07:38
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialGaugeQueryEntity extends ObjectEntity {

    /**
     * 物料编码
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 治具编号
     */
    @Query(queryType = QueryType.LIKE)
    private String gaugeCode;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}