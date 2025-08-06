package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

/**
 * 生产订单
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
public class ProductionOrderEntity extends ObjectEntity {

    private String orderId;

    private String parentOrderId;

    private Date certificateTime;

    private String machineTypeId;

    private String machineTypeName;

    private String materialCode;

    private String materialName;

    private String workCenterName;

    private String processRouteCode;

    private Integer plannedQuantity;

    private Integer accomplishQuantity;

    private String unit;

    private Integer status;

    private Integer closeStatus;

    private Integer relaxationQuantity;

    /**
     * 订单类别(1-NPI；2-量产)
     */
    private String orderType;
    private String orderTypeDesc;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;

    private ProcessRouteDetailsEntity processDetails;

}
