package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class C0002LabelEntity extends ObjectEntity {

    private Integer id;

    /**
     * 标签类别(1：内箱,2：外箱)
     */
    private String labelType;
    /**
     * Leed Free From
     */
    private String leedFreeFrom;
    /**
     * To
     */
    private String destination;
    /**
     * PKG.ID
     */
    private String pkgId;
    /**
     * PURCHASE.PR.DER.OR
     */
    private String derOr;
    /**
     * 厂内料号
     */
    private String factoryMaterialNumber;
    /**
     * 客户料号
     */
    private String customMaterialNumber;
    /**
     * 标签日期
     */
    private Date labelDate;
    /**
     * 发货数量
     */
    private Integer deliveryQuantity;
    /**
     * 整箱数量
     */
    private Integer packageQuantity;
    /**
     * 内箱数量
     */
    private Integer innerBoxQuantity;
    /**
     * 最小包装数量
     */
    private Integer minPackagingQuantity;
    /**
     * 当前箱
     */
    private Integer currentPackage;
    /**
     * 总箱数
     */
    private Integer totalBoxNumber;
    /**
     * 是否报税(1：是，2：否)
     */
    private String isBond;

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
