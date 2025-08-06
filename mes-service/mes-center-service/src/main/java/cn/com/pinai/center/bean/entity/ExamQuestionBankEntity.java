package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

@Data
public class ExamQuestionBankEntity extends ObjectEntity {

    private Long id;

    /**
     * 试题唯一标识
     */
    private String questionId;

    /**
     * 试题类型
     */
    private String questionType;

    /**
     * 范围名称
     */
    private String machineTypeName;

    /**
     * 考察范围编码
     */
    private String scopeId;

    /**
     * 试题内容
     */
    private String questionContent;

    /**
     * 试题选项
     */
    private String questionOption;

    /**
     * 是否多选
     */
    private String isMultiple;

    /**
     * 试题答案
     */
    private String questionResult;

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
     * 考察范围名称
     */
    private String scopeName;
}
