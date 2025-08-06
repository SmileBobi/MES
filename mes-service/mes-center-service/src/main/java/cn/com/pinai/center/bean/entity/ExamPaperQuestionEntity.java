
package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目实体类
 */

@Data
public class ExamPaperQuestionEntity extends ObjectEntity {

    private Long id;

    /**
     * 试卷编码
     */
    private String paperId;

    /**
     * 试题唯一标识
     */
    private String questionId;

    /**
     * 试题分数
     */
    private Double questionScore;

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
