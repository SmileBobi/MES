
package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class ExamUserEntity extends ObjectEntity {

    private Long id;

    /** 用户ID */
    private String userId;

    /**
     * 试卷编码
     */
    private String paperId;

    /**
     * 试卷名称
     */
    private String paperName;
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
    private String paperStatus;

    /** 考试状态 */
    private String examStatus;

    /** 考试开始时间 */
    private Date startTime;

    /** 考试结束时间 */
    private Date endTime;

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
