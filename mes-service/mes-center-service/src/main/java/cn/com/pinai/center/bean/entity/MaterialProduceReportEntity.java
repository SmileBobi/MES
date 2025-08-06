package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationEntity;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 * 物料工序报工表
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MaterialProduceReportEntity extends ObjectEntity {


    private Long id;

    /**
     * 物料工序报工ID
     */
    private String reportId;

    /**
     * 物料产品编码 / 产品序列号
     */
    private String materialProductionCode;

    /**
     * 物料产品副编码 / 产品副序列号
     */
    private String materialProductionCodeAuxiliary;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 设备ID
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 产品ID
     */
    private String productionLineId;

    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 工序编码
     */
    private String procedureCode;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * 操作类型【1-初判;2-复判】
     */
    private String operationType;

    /**
     * 报工类型
     */
    private String reportType;

    /**
     * 锁定状态【1-锁定;0-未锁定】
     */
    private Integer reportLock;

    /**
     * 包装箱号
     */
    private String packageCode;

    /**
     * 报工结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 原材料批次号
     */
    private String tcoLot;

    /**
     * 额外信息
     */
    private String extraInfo;

    /**
     * 异常编码
     */
    private String errorCode;

    /**
     * 新纪录标识 1 新纪录，0 旧记录
     */
    private Boolean newRecord;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "operationUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String operationUsername;

    @RelationEntity(relationFor = RelationHandlerIdentifier.ORDER_INFO,
            relationCondition = @RelationCondition(selfField = "orderId",
                    batchRelationField = "orderIds",
                    resultRelationField = "orderId"))
    private ProductionOrderEntity orderInfo;

    @RelationField(relationFor = RelationHandlerIdentifier.MACHINE_TYPE_INFO,
            field = "name",
            relationCondition = @RelationCondition(selfField = "machineTypeId",
                    batchRelationField = "machineTypeIds",
                    resultRelationField = "machineTypeId"
            ))
    private String machineTypeName;

    @RelationField(relationFor = RelationHandlerIdentifier.PRODUCE_ERROR_INFO,
            field = "errorReason",
            relationCondition = @RelationCondition(selfField = "errorCode",
                    batchRelationField = "errorCodes",
                    resultRelationField = "errorCode"
            ))
    private String errorReason;

    @RelationField(relationFor = RelationHandlerIdentifier.PACKAGE_RECORDS_INFO,
            field = "status",
            relationCondition = @RelationCondition(selfField = "packageCode",
                    batchRelationField = "packageCodes",
                    resultRelationField = "packageCode"
            ))
    private String isTrunk;

    /**
     * 产品日期
     */
    private Date productionDate;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    private Boolean unbindSign;

    /**
     * 重绘标识，1 重绘 0 正常
     */
    private Boolean repaintSign;
}
