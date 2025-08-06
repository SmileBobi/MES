package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 3514焊接线激光焊接报告实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TfofLaserReportEntity extends BaseMaterialProduceReportEntity {


    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 治具编号
     */
    private String abrasivesCode;

    /**
     * 点位信息
     */
    private List<LaserAutomationPointDataEntity> pointData;

    /**
     * 总点位
     */
    private Integer totalPoint;

    /**
     * 其他参数信息
     */
    private LaserAutomationOtherArrayDataEntity otherData;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;
}