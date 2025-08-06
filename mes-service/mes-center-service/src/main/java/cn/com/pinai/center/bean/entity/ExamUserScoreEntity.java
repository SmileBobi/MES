
package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class ExamUserScoreEntity extends ObjectEntity {

    private Long id;

    /** 员工ID */
    private String userId;

    /** 员工ID */
    private String userName;

    /** 手机号 */
    private String phone;

    /** 试卷编码 */
    private String paperId;

    /** 试卷名称 */
    private String paperName;

    /** 得分 */
    private Double score;

    /** 考试完成时间 */
    private Date examTime;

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
