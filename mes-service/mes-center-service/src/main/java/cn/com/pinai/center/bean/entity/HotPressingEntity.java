package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

@Data
public class HotPressingEntity extends ObjectEntity {

    private Long id;

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 产线
     */
    private String productionLine;

    /**
     * 治具编码
     */
    private String gaugeCode;

    /**
     * 班次
     */
    private String classes;

    /**
     * 贴膜周转标签
     */
    private String filmApplicationLabel;

    /**
     * 周转数量
     */
    private Integer turnoverQuantity;

    /**
     * 使用数量
     */
    private Integer useCount;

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
