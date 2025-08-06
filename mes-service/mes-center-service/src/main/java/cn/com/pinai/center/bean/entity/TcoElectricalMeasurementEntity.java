package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

/**
 * @description TCO电测数据实体类
 * @date 2024/11/05
 * @author ljz
 */
@Data
public class TcoElectricalMeasurementEntity extends ObjectEntity {
    private Long id;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 产线编号
     */
    private String productionLineId;

    /**
     * 产线名称
     */
    private String productionLineName;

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
     * 电阻值
     */
    private Double resistanceValue;

    /**
     * 班次
     */
    private String classes;

    /**
     * 结果【1-OK;0-NG】
     */
    private Integer result;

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
