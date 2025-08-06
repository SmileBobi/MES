package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-12 11:35:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GaugeUpkeepWarningEntity extends ObjectEntity {


    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;


    /**
     * 预警阈值
     */
    private Integer warningThreshold;

    /**
     * 当前阈值
     */
    private Integer currentThreshold;

    /**
     * 治具状态：1 已保养 0 预警中
     */
    private Integer status;

    /**
     * 治具状态：1 已保养 0 预警中
     */
    private String statusDesc;

    /**
     * 预警时间
     */
    private Date warningTime;

    /**
     * 治/模具类别：1 治具、2 模具
     */
    private String category;



}