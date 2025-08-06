package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PackageTransferEntity extends ObjectEntity {


    private Integer id;

    /**
     * 单据编号
     */
    private String transferCode;

    /**
     * 订单id
     */
    private String orderId;

    /**
     * 新箱号
     */
    private String newPackage;

    /**
     * 旧箱号
     */
    private String oldPackage;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 新 物料编码 / 料号
     */
    private String newMaterialCode;

    /**
     * 旧 物料编码 / 料号
     */
    private String oldMaterialCode;

    /**
     * 状态:已审核、未审核
     */
    private Integer status;

    private String statusDesc;

    @RelationField(relationFor = RelationHandlerIdentifier.PACKAGE_RECORDS_INFO,
            field = "accomplishQuantity",
            relationCondition = @RelationCondition(selfField = "newPackage",
                    batchRelationField = "packageCodes",
                    resultRelationField = "packageCode"))
    private String accomplishQuantity;

    @RelationField(relationFor = RelationHandlerIdentifier.PACKAGE_RECORDS_INFO,
            field = "packageCapacity",
            relationCondition = @RelationCondition(selfField = "newPackage",
                    batchRelationField = "packageCodes",
                    resultRelationField = "packageCode"))
    private String packageCapacity;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserName;
}