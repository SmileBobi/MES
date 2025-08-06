package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

/**
 * @author ljz
 * @description TCO电测阻值规则实体类
 * @date 2024/11/04
 */
@Data
public class TcoResistanceEntity extends ObjectEntity {
    private Long id;

    /**
     * 机种id
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 电阻上限
     */
    private Double resistanceUpperLimit;

    /**
     * 电阻下限
     */
    private Double resistanceLowerLimit;

    /**
     * 单据状态:已审核、未审核
     */
    private Integer status;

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
