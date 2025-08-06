
package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.List;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷实体
 */

@Data
public class ExamPaperEntity extends ObjectEntity {

    private Long id;

    /**
     * 试卷编码
     */
    private String paperId;

    /**
     * 试卷名称
     */
    private String paperName;

    /**
     * 试卷配置
     */
    private String paperConfig;

    /**
     * 试题数量
     */
    private Integer questionCount;

    /**
     * 答题时长（分钟）
     */
    private Integer examDuration;

    /**
     * 试卷状态
     */
    private String status;

    /**
     * 选择人数
     */
    private Integer userCount;

    /**
     * 待分发的员工 ID
     */
    private String pendingUserIds;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO, field = "nickname", 
            relationCondition = @RelationCondition(selfField = "createUser", 
            batchRelationField = "userIds", resultRelationField = "userId"))
    private String createUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO, field = "nickname", 
            relationCondition = @RelationCondition(selfField = "updateUser", 
            batchRelationField = "userIds", resultRelationField = "userId"))
    private String updateUser;

    /**
     * 已分发的员工 ID
     */
    private List<String> pendUserIds;
}
