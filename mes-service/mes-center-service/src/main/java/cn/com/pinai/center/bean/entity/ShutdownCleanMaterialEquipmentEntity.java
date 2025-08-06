package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class ShutdownCleanMaterialEquipmentEntity extends ObjectEntity {

    private Integer id;

    /**
     * 设备id
     */
    private String equipmentId;
    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 停机开始时间
     */
    private Date startTime;

    /**
     * 停机结束时间
     */
    private Date endTime;

    /**
     * 停机状态（1：是，0：否）
     */
    private String status;

    private String statusDesc;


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
