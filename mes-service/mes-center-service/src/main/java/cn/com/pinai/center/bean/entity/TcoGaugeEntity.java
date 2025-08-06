package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
public class TcoGaugeEntity extends ObjectEntity {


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

}