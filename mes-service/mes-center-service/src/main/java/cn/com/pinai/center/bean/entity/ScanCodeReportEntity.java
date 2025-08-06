package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 扫码报工实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ScanCodeReportEntity extends ObjectEntity {

    private Long id;

    /**
     * 工单号
     */
    private String orderId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 产品序列号
     */
    private String materialProductionCode;

    /**
     * 箱号
     */
    private String packageCode;

    /**
     * 箱号流水
     */
    private String packageNumber;

    /**
     * 箱子容量
     */
    private Integer packageCapacity;

    /**
     * 客户
     */
    private String customId;

    /**
     * 包装时间
     */
    private Date packageTime;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    private Integer unbindSign;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;

    private String operationUser;

    private Date operationTime;

    private String customMaterialNumber;

}