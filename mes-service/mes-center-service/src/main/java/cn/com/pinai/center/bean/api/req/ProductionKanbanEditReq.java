package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.ProductionLineScheduleEntity;
import cn.com.pinai.center.bean.entity.ProductionLineTimeEntity;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(description = "生产看板配置表编辑入参")
public class ProductionKanbanEditReq extends CommonRequest {

    @ApiModelProperty(value = "看板ID")
    private String kanbanId;

    @ApiModelProperty(value = "机种编码")
    private String machineTypeId;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "看板日期（对应考勤日期）")
    private LocalDate kanbanDate;

    @ApiModelProperty(value = "统计开始时间")
    private LocalDateTime statisticsStartTime;

    @ApiModelProperty(value = "统计结束时间")
    private LocalDateTime statisticsEndTime;

    @ApiModelProperty(value = "A班开始时间")
    private LocalDateTime shiftAStartTime;

    @ApiModelProperty(value = "A班结束时间")
    private LocalDateTime shiftAEndTime;

    @ApiModelProperty(value = "B班开始时间")
    private LocalDateTime shiftBStartTime;

    @ApiModelProperty(value = "B班结束时间")
    private LocalDateTime shiftBEndTime;

    @ApiModelProperty(value = "产线产出明细配置【产线排班】")
    private List<ProductionLineScheduleEntity> productionLineSchedule;

    @ApiModelProperty(value = "产线时间配置【产线统计时间区间】")
    private List<ProductionLineTimeEntity> productionLineStatisticsTime;

    @ApiModelProperty(value = "设备产出明细选择设备列表")
    private List<String> equipmentOutput;

    @ApiModelProperty(value = "不良预警选择设备列表")
    private List<String> equipmentYieldWarning;

    @ApiModelProperty(value = "设备不良(ng)趋势")
    private List<String> equipmentNgTrend;

    @ApiModelProperty(value = "工序产量趋势")
    private List<String> produceOutputTrend;

    @ApiModelProperty(value = "工序不良比例")
    private List<String> produceNgYield;


}