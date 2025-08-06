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
* 物料清单表
* </p>
*
* @author pinai
* @since 2023-05-30 09:23:14
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialBillQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 物料编码
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 物料名称
     */
    @Query(queryType = QueryType.LIKE)
    private String materialName;

    /**
     * TCO物料编码
     */
    @Query(queryType = QueryType.LIKE)
    private String tcoMaterialCode;

    /**
     * TCO物料名称
     */
    @Query(queryType = QueryType.LIKE)
    private String tcoMaterialName;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    @Query(queryType = QueryType.EQ)
    private Integer billState;

}