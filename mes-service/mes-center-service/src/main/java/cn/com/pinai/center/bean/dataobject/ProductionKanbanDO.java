package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.center.bean.entity.ProductionLineScheduleEntity;
import cn.com.pinai.center.bean.entity.ProductionLineTimeEntity;
import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产看板配置表
 * </p>
 *
 * @author linpl
 * @since 2022-03-15 14:35:24
 */
@Data
@TableName(value = "t_production_kanban", autoResultMap = true)
public class ProductionKanbanDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 看板ID
     */
    @TableField(updateStrategy = FieldStrategy.NEVER)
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
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<ProductionLineScheduleEntity> productionLineSchedule;

    /**
     * 产线时间配置【产线统计时间区间】
     */
    @TableField(typeHandler = ProductionLineTimeTypeHandler.class)
    private List<ProductionLineTimeEntity> productionLineStatisticsTime;

    /**
     * 设备产出明细选择设备列表【存储设备编码，以 , 分隔】
     */
    private String equipmentOutput;

    /**
     * 不良预警选择设备列表【存储设备编码列表，以 , 分隔】
     */
    private String equipmentYieldWarning;

    /**
     * 设备不良(ng)趋势【存储设备编码列表，以 , 分隔】
     */
    private String equipmentNgTrend;

    /**
     * 工序产量趋势【存储工序编码列表，以 , 分隔】
     */
    private String produceOutputTrend;

    /**
     * 工序不良比例【存储工序编码列表，以 , 分割】
     */
    private String produceNgYield;


}
