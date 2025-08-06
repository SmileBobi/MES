package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class TcoInsideFeedingEntity extends ObjectEntity {

    private Integer id;

    /**
     * 原材料批次号
     */
    private String materialCode;

    private Date addTime;

    /**
     * 成品料号
     */
    private String finishedProductMaterialCode;

    /**
     * 料号
     */
    private String shipmentItemNo;

    /**
     * 型号
     */
    private String model;

    /**
     * 产线
     */
    private String productionLine;

    /**
     * 班次
     */
    private String classes;

    /**
     * 领料数
     */
    private Integer count;

    /**
     * 确认状态：1. 已确认   2. 未确认
     */
    private Integer confirmStatus;

    /**
     * 确认时间
     */
    private Date confirmTime;


    /**
     * 确认人
     */
    private String confirmUser;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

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
