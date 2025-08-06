package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 3514焊接线激光焊接点位信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LaserPointDataEntity extends ObjectEntity {


    private Integer id;

    /**
     * 设备id
     */
    private String equipmentId;

    /**
     * 治具编码
     */
    private String gaugeCode;

    /**
     * 序列号
     */
    private String materialProductionCode;

    /**
     * 点位
     */
    private Integer pointId;

    /**
     * 摆放位置
     */
    private String tag;

    /**
     * 总点位数
     */
    private Integer reportCount;

    /**
     * 其它参数信息
     */
    private String extraInfo;

    /**
     * 是否是第一次报工(1:是，0：否)
     */
    private String firstReport;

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

}