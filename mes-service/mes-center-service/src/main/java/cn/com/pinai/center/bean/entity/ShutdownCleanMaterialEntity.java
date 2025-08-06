package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class ShutdownCleanMaterialEntity extends ObjectEntity {

    private Integer id;

    /**
     * 产线id
     */
    private String productionLineId;
    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 设备id
     */
    private String equipmentId;
    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 成品料号
     */
    private String finishedProductMaterialCode;

    /**
     * TCO料号
     */
    private String shipmentItemNo;

    /**
     * 停机时长
     */
    private Integer shutdownDuration;

    /**
     * 停机开始时间
     */
    private Date startTime;

    /**
     * 停机结束时间
     */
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
