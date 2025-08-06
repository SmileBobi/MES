package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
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
public class GaugeMaintenanceWarningEntity extends ObjectEntity {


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
     * 开始维修时间
     */
    private Date maintenanceStartTime;

    /**
     * 超时时长
     */
    private Integer timeoutDuration;

    /**
     * 预警状态（1-已完成；0-预警中）
     */
    private Integer status;

    /**
     * 预警状态（1-已完成；0-预警中）
     */
    private String statusDesc;

    /**
     * 预警时间
     */
    private Date warningTime;



}