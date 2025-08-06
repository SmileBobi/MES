package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

/**
 * @author linpl
 */
@Data
public class CustomEntity extends ObjectEntity {

    private Long id;

    private String customId;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 审核用户
     */
    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "checkUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String checkUser;
    /**
     * 审核时间
     */
    private Date checkTime;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUser;

}
