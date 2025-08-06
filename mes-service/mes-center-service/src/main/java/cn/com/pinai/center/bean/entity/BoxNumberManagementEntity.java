package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

/**
 * @author ljz
 */
@Data
public class BoxNumberManagementEntity extends ObjectEntity {

    private Long id;

    private String boxNumber;

    private Integer status;

    private Integer daysAllowed;

    private String dateAllowed;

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

    /**
     * 创建时间
     */
    protected Date createTime;

    private Integer unbindStatus;

    private String workProcedureCode;

    private String workProcedureName;

    /**
     * 是否锁定(1:锁定，0：未锁定)
     */
    private String isLock;

}
