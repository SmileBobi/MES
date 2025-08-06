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
* 制程条件管制
* </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcessConditionControlEntity extends ObjectEntity {


    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称（管制内容）
     */
    private String workProcedureName;

    /**
     * 规格值（mm）
     */
    private BigDecimal specificationValue;

    /**
     * 公差（mm）
     */
    private BigDecimal tolerance;

    /**
     * 规格说明
     */
    private String description;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

}