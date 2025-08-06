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
* 检验规格
* </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class InspectNormsQueryEntity extends ObjectEntity {

    /**
     * 检验项名称
     */
    @Query(queryType = QueryType.LIKE)
    private String inspectName;

    /**
     * 检验规格
     */
    @Query(queryType = QueryType.LIKE)
    private String norms;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    private String createNickname;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    @Query(field = "material_code", queryType = QueryType.EQ)
    private String materialCode;
}