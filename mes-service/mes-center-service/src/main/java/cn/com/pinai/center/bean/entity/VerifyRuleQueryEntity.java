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
* 序列号编码规则表
* </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class VerifyRuleQueryEntity extends ObjectEntity {

    /**
     * 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String type;

    /**
     * 标记
     */
    @Query(queryType = QueryType.LIKE)
    private String flag;


    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}