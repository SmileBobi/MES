package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeEntity extends ObjectEntity {


    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;


    /**
     * 序列号上限个数
     */
    private Integer serialNumberUpperLimit;

    /**
     * 冶具良率下限
     */
    private Integer yieldFloor;

    /**
     * 治具状态：1 正常 2 保养中
     */
    private Integer gaugeStatus;

    /**
     * 单据状态:已审核、未审核
     */
    private Integer status;

    /**
     * 使用次数
     */
    private Long useCount;

    /**
     * 保养周期
     */
    private Long maintainCycle;

    /**
     * 上次保养次数
     */
    private Long lastMaintainCount;

    /**
     * 预估下次保养次数
     */
    private Long estimateMaintainCount;

    /**
     * 距离下次保养还剩次数
     */
    private Long surplusUseCount;

    /**
     * 备注
     */
    private String remark;

    /**
     * 治/模具类别：1 治具、2 模具
     */
    private String category;
    /**
     * 治具类别
     */
    private String gaugeType;

    /**
     * 寿命上限
     */
    private Long lifeUpperLimit;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;

    private String statusDesc;

    private String gaugeStatusDesc;

    private String gaugeTypeDesc;

    private String categoryDesc;

    private Date creationDate;

    private String procedureCode;

    private String procedureName;

    private String machineCode;

    private String machineName;

    private Integer cavity;

    private Integer maintenanceWarningThreshold;

    private String sheetCode;

    private String gaugeSheetName;

    private String gaugeSheetAddress;

    private String measurementDataName;

    private String measurementDataAddress;

    private Date maintenanceStartTime;

    private Integer timeoutDuration;

    private Date acceptTime;

    private String acceptName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "acceptName",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String acceptUserName;

    private Date lastUseDate;

}