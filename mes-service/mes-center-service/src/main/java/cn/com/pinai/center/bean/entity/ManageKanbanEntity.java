package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 管理看板配置表
* </p>
*
* @author pinai
* @since 2022-12-15 17:24:36
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ManageKanbanEntity extends ObjectEntity {


    private Integer id;

    /**
     * 机种产量
     */
    private String modelOutput;

    /**
     * 产品产量
     */
    private String productOutput;

    /**
     * 机种产量趋势
     */
    private String modelOutputTrend;

    /**
     * 设备宕机次数（机种id)
     */
    private String downtimeMachineTypeId;

    /**
     * 设备宕机次数（设备id）
     */
    private String downtimeEquipmentId;

    /**
     * 产品达成率（机种id）
     */
    private String achievementRateMachineTypeId;

    /**
     * 产品达成率趋势
     */
    private String productAchievementRateTrend;

    /**
     * 机种不良（机种id）
     */
    private String poorMachineTypeId;

}