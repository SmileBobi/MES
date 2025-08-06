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
* 物料产品批次表
* </p>
*
* @author pinai
* @since 2023-05-25 17:26:41
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialBatchQueryEntity extends ObjectEntity {

    /**
     * 物料编码
     */
    @Query(queryType = QueryType.LIKE)
    private String code;

    /**
     * 物料名称
     */
    @Query(queryType = QueryType.LIKE)
    private String name;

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