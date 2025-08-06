package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 机种每日出勤表
* </p>
*
* @author linpl
* @since 2022-03-08 13:57:52
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ModelsAttendanceEntity extends ObjectEntity {


    private Integer id;

    /**
     * 考勤编码
     */
    private String attendanceId;

    /**
     * 考勤日期
     */
    private LocalDate attendanceDate;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 班次【A、B】
     */
    private String shift;

    /**
     * 应到人数
     */
    private Integer supposedNum;

    /**
     * 实到人数
     */
    private Integer actualNum;

    /**
     * 状态【1-已审核；2-未审核】
     */
    private Integer status;

    /**
     * 审核人
     */
    private String auditor;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    // 关联字段
    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserNickname;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "auditor",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String auditorNickname;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserNickname;

}