package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 产品外观总检报告实体
 *
 * @author sw
 * @since 2023-04-31 10:50:23
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductAppearanceReportEntity extends BaseMaterialProduceReportEntity {

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编号
     */
    private String materialCode;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;
}