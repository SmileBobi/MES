package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

@Data
public class ShippingLabelEntity extends ObjectEntity {

    private Integer id;

    /**
     * 客户id
     */
    private String customId;
    /**
     *厂内标签编码
     */
    private String factoryCode;
    /**
     *客户标签编码
     */
    private String customCode;
    /**
     *客户料号
     */
    private String customMaterialCode;
    /**
     *客户批次号
     */
    private String customBatchCode;
    /**
     *卷盘号
     */
    private String reelCode;
    /**
     *类型
     */
    private String type;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 发货数量
     */
    private Integer shipmentQuantity;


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
