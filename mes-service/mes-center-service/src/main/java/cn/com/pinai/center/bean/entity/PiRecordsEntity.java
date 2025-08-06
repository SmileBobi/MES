package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;

@Data
public class PiRecordsEntity extends ObjectEntity {

    private Long id;

    /** 订单ID */
    private String orderId;

    /** 物料编码 */
    private String materialCode;

    /** 设备编码 */
    private String deviceCode;

    /** 治具编码 */
    private String gaugeCode;

    /** 产线 */
    private String productionLine;

    /** 原料标签 */
    private String materialLabel;

    /** 原料料号 */
    private String rawMaterialCode;

    /** 原料批次 */
    private String rawMaterialBatch;

    /** 原料数量 */
    private Double rawMaterialNumber;

    /** 周转标签 */
    private String turnoverLabel;

    /** 周转数量 */
    private Long turnoverQuantity;

    /** 使用数量 */
    private Long usedNumber;

    /** 是否允许跨订单 0-否，1-是 */
    private String crossOrder;

    /** pi膜类别 A-正膜，B-反膜 */
    private String piType;

    /** 班次 */
    private String shift;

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

    /**
     * 批次号（只给打印用）
     */
    private String batchNumber;

    /**
     * 日期（只给打印用）
     */
    private String datestr;

    private String crossOrderDesc;

    private String piTypeDesc;
}
