package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class WorkProcedureEntity extends ObjectEntity {

    private Long id;
    /**
     * 单据编号
     */
    private String code;
    /**
     * 工序名称
     */
    private String name;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 预警工序：1. 是   2. 否
     */
    private Integer warningProcedure;

    /**
     * 良率下限
     */
    private Double lowLimit;

    /**
     * 是否计算复判:1. 是   2. 否
     */
    private Integer calculateReJudgment;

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
