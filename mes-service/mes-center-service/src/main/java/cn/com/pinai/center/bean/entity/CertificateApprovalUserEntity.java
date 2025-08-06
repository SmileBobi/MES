package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 证书审批人表
* </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CertificateApprovalUserEntity extends ObjectEntity {


    private Integer id;

    /**
     * 用户编号
     */
    private String userId;

    /**
     * 姓名
     */
    private String nickname;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 1:工程部 2：品保部
     */
    private Integer department;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;

}