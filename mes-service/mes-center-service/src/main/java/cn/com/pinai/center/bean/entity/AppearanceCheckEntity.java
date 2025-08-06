package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 外形校验记录表
* </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class AppearanceCheckEntity extends ObjectEntity {


    private Integer id;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 设备ID
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 产线ID
     */
    private String productionLineId;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 班次：白，夜
     */
    private String shift;

    /**
     * 贴膜周转标签1
     */
    private String filmTurnoverLabel;

    /**
     * 贴膜周转标签2
     */
    private String filmTurnoverLabel2;

    /**
     * 贴膜周转标签3
     */
    private String filmTurnoverLabel3;

    /**
     * 贴膜周转标签4
     */
    private String filmTurnoverLabel4;

    /**
     * 周转标签
     */
    private String turnoverLabel;

    /**
     * 周转数量
     */
    private Integer turnoverNum;

    /**
     * 使用数量
     */
    private Integer useNum;

    /**
     * cu
     */
    private Integer cu;


    /**
     * cu名称
     */
    private String cuName;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

    /**
     * 批次号
     */
    private String batchNumber;

    /**
     * 日期
     */
    private String date;
}