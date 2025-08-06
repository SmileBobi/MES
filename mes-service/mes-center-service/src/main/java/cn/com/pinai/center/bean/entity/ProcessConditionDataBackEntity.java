package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationEntity;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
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
public class ProcessConditionDataBackEntity extends ObjectEntity {


    private Long id;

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
     * 产品ID
     */
    private String productionLineId;

    /**
     * 产线名称
     */
    private String productionLineName;

    /**
     * 治具编码
     */
    private String gaugeCode;

    /**
     * PI正膜标签
     */
    private String piPositiveLabel;

    /**
     * PI反膜标签
     */
    private String piNegativeLabel;

    /**
     * 周转标签
     */
    private String turnoverLabel;

    /**
     * 创建用户编号
     */
    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUser;

    /**
     * 创建时间
     */
    private Date createTime;
}
