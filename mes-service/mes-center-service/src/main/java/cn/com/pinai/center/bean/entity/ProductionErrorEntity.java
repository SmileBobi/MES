package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;

import java.time.LocalDateTime;
import java.util.Date;

import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 生产异常原因表
* </p>
*
* @author linpl
* @since 2022-04-21 14:53:46
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductionErrorEntity extends ObjectEntity {


    private Integer id;

    /**
     * 单据编码
     */
    private String errorCode;

    /**
     * 异常原因
     */
    private String errorReason;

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
    protected String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String updateUser;

}