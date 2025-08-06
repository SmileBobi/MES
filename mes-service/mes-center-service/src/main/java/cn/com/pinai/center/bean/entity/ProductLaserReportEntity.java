package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 产品激光焊接报告实体
 *
 * @author sw
 * @since 2022-07-31 10:50:23
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductLaserReportEntity extends BaseMaterialProduceReportEntity {


    /**
     * 激光报工类型
     */
    private String laserReportType;

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 磨料磨具序列号
     */
    private String abrasivesCode;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;
}