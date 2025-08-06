package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
* <p>
* 制程条件管制
* </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcessConditionControlQueryEntity extends ObjectEntity {
    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;
    /**
     * 工序名称（管制内容）
     */
    @Query(queryType = QueryType.LIKE)
    private String workProcedureName;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

}