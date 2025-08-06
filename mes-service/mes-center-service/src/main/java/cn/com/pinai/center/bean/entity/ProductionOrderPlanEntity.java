package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationEntity;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ProductionOrderPlanEntity extends ObjectEntity {

    private String orderId;

    private String orderIds;

    private String parentOrderId;

    private Date certificateTime;

    private String materialCode;

    private String materialName;

    private String workCenterName;

    private Integer plannedQuantity;

    private Integer accomplishQuantity;

    private String processRouteCode;

    private String processRouteName;

    private String unit;

    private Integer status;

    private Integer closeStatus;

    @RelationEntity(relationFor = RelationHandlerIdentifier.ORDER_DETAIL_PLAN,
            useCache = false,
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private List<ProductionOrderDetailEntity> plans;
}
