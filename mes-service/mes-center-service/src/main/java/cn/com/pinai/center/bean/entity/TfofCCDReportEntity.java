package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.bean.api.entity.CCDAutomationImageDataEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 3514CCD报告实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TfofCCDReportEntity extends BaseMaterialProduceReportEntity {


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
     * 总点位数
     */
    private Integer totalPoint;

    /**
     * 点位信息
     */
    private List<CCDAutomationImageDataEntity> pointData;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;
}