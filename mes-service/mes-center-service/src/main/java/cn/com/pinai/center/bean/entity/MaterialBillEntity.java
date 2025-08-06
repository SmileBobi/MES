package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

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
public class MaterialBillEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * TCO物料编码
     */
    private String tcoMaterialCode;

    /**
     * TCO物料名称
     */
    private String tcoMaterialName;

    /**
     * 用量
     */
    private BigDecimal dosage;

    /**
     * 单位
     */
    private String company;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String updateUser;

}