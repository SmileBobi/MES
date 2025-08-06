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
* 吸塑盒报工表
* </p>
*
* @author pinai
* @since 2023-06-20 08:47:25
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class BlisterBoxReportEntity extends ObjectEntity {


    private Integer id;

    /**
     * 单据编号
     */
    private String reportId;

    /**
     * 原材料批次
     */
    private String rawMaterialBatch;

    /**
     * 产线ID
     */
    private String productionLineId;

    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 设备ID
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 电阻值上限
     */
    private Double resistanceUpperLimit;

    /**
     * 电阻值下限
     */
    private Double resistanceLowerLimit;

    /**
     * 电阻值
     */
    private Double resistance;

    /**
     * 报工结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 操作人
     */
    private String operationUser;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String operationUserName;

    /**
     * 操作时间
     */
    private Date operationTime;

}