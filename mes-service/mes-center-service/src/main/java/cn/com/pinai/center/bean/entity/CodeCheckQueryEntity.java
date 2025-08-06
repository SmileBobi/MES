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
* 喷码校验表
* </p>
*
* @author pinai
* @since 2025-04-19 08:26:19
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CodeCheckQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;


    @Query(field = "update_user", queryType = QueryType.IN)
    private List<String> userIds;

    /**
     * 创建用户
     */
    private String createNickname;
}