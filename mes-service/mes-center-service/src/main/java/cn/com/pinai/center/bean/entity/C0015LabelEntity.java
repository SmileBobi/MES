package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

import java.util.Date;

@Data
public class C0015LabelEntity extends ObjectEntity {

    private Integer id;

    /**
     * 标签类别(1：内箱：NX，2：外箱:WX)
     */
    private String labelType;

    /**
     * 厂内料号
     */
    private String factoryMaterialNumber;

    /**
     * MPN
     */
    private String mpn;

    /**
     * 客户料号
     */
    private String customMaterialNumber;

    /**
     * 供应商代码
     */
    private String supplierCode;

    /**
     * 批次号
     */
    private String batchNumber;

    /**
     * 生产日期(标签日期)
     */
    private Date labelDate;

    /**
     * 包装数量
     */
    private Integer packagingQuantity;

    /**
     * 流水号
     */
    private String serialNumber;

    /**
     * PO号
     */
    private String poNo;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

}
