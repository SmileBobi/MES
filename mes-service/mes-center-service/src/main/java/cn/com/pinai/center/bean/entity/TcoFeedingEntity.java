package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class TcoFeedingEntity extends ObjectEntity {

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
    /**
     * 铜片类别
     */
    private String copperPlateModel;
    /**
     * 已打印数量
     */
    private Integer printedQuantity;
    /**
     * 已消耗数量
     */
    private Integer deductionOfRemainingQuantity;
    /**
     * 剩余可打印数量
     */
    private Integer residuePrintQuantity;
    /**
     * 产线编号
     */
    private String productionLineId;
    /**
     * 摆TCO数
     */
    private Integer swingTco;
    /**
     * 手动摆TCO数
     */
    private Integer handSwingTco;
    /**
     * NG数量
     */
    private Integer ngCount;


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
