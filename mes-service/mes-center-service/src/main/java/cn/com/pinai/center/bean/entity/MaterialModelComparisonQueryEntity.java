package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

/**
 * 用户查询
 *
 * @author pinai
 * @date 2021/12/16
 */
@Data
public class MaterialModelComparisonQueryEntity extends PageQueryEntity {

    @Query(queryType = QueryType.LIKE)
    private String code;

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.LIKE)
    private Integer billState;

    @Query(queryType = QueryType.LIKE)
    private String model;
}
