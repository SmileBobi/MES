package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
public class CodeCheckEntity extends ObjectEntity {


    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 喷码开头校验内容
     */
    private String checkContent;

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