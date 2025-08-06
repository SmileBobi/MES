package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.Date;

/**
* <p>
* 目标产量表
* </p>
*
* @author linpl
* @since 2022-03-10 10:08:01
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class TargetYieldEntity extends ObjectEntity {


    private Long id;

    /**
     * 单据编码
     */
    private String yieldId;

    /**
     * 考勤日期
     */
    private LocalDate attendanceDate;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 机种id
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * A-白班，B-夜班
     */
    private String shift;

    /**
     * 目标产量
     */
    private Integer targetYield;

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