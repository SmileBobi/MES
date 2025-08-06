package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 生产看板配置表
* </p>
*
* @author linpl
* @since 2022-03-15 14:35:24
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductionKanbanEntity extends ObjectEntity {


    private Integer id;

    /**
     * 看板ID
     */
    private String kanbanId;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 看板日期（对应考勤日期）
     */
    private LocalDate kanbanDate;

    /**
     * 统计开始时间
     */
    private LocalDateTime statisticsStartTime;

    /**
     * 统计结束时间
     */
    private LocalDateTime statisticsEndTime;

    /**
     * A班开始时间
     */
    private LocalDateTime shiftAStartTime;

    /**
     * A班结束时间
     */
    private LocalDateTime shiftAEndTime;

    /**
     * B班开始时间
     */
    private LocalDateTime shiftBStartTime;

    /**
     * B班结束时间
     */
    private LocalDateTime shiftBEndTime;

    /**
     * 产线产出明细配置【产线排班】
     */
    private List<ProductionLineScheduleEntity> productionLineSchedule;

    /**
     * 产线时间配置【产线统计时间区间】
     */
    private List<ProductionLineTimeEntity> productionLineStatisticsTime;

    /**
     * 设备产出明细选择设备列表【存储设备编码，以 , 分隔】
     */
    private List<String> equipmentOutput;

    /**
     * 不良预警选择设备列表【存储设备编码列表，以 , 分隔】
     */
    private List<String> equipmentYieldWarning;

    /**
     * 设备不良(ng)趋势【存储设备编码列表，以 , 分隔】
     */
    private List<String> equipmentNgTrend;

    /**
     * 工序产量趋势【存储工序编码列表，以 , 分隔】
     */
    private List<String> produceOutputTrend;

    /**
     * 工序不良比例【存储工序编码列表，以 , 分割】
     */
    private List<String> produceNgYield;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserNickname;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "updateUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String updateUserNickname;

}