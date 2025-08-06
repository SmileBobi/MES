package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.GaugeYieldWarningService;
import cn.com.pinai.center.service.YieldWarnDetailService;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.hutool.core.util.NumberUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 冶具预警定时任务
 */
@Component
@Slf4j
public class RecordGaugeYieldJobHandler {

    @Resource
    private GaugeRepository gaugeRepository;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private GaugeYieldWarningService gaugeYieldWarningService;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private ESReportRepository eSReportRepository;


    @Value("${scheduled-task-run}")
    private String runFlag;

    @Scheduled(cron = "0 0 0,2,4,6,8,10,12,14,16,18,20,22 * * ? ")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                this.exec();
            }
        } catch (Exception e) {
            log.error("记录冶具良率异常", e);
        }
    }

    private void exec() {
        Date todayEightClock = DateHelper.getTodayEightClock();
        // 获取所有可用（已审核）冶具
        List<GaugeEntity> gaugeList = gaugeRepository.listAvailable();
        List<MaterialProduceReportEntity> entityList = materialProduceReportRepository.listByReportType(ReportTypeEnum.CCD.getType(), todayEightClock, new Date());

        // 筛选CCD过站产品OK的数据
        List<String> entityOkList = entityList.stream().filter(X -> X.getResult() == 1).map(MaterialProduceReportEntity::getMaterialProductionCode).collect(Collectors.toList());
        // 筛选CCD过站产品NG的数据
        List<String> entityNgList = entityList.stream().filter(X -> X.getResult() == 0).map(MaterialProduceReportEntity::getMaterialProductionCode).collect(Collectors.toList());

        // 统计OK的冶具的数量
        Integer gaugeOkNumber = 0;
        // 统计NG的冶具的数量
        Integer gaugeNgNumber = 0;
        // 总数
        Integer total = 0;
        for (GaugeEntity gauge : gaugeList) {
            // 获取冶具良率告警值
            Integer lowerLimit = gauge.getYieldFloor();

            gaugeOkNumber = getCount(entityOkList, gaugeOkNumber, gauge.getGaugeCode(), true);
            gaugeNgNumber = getCount(entityNgList, gaugeNgNumber, gauge.getGaugeCode(), false);
            total = gaugeOkNumber + gaugeNgNumber;
            // 计算冶具当前良率
            Integer currentYield = (int) getYieldRate(gaugeOkNumber, total);

            log.info("冶具 : {}，当前良率预警下限 : {}，报工OK数量 : {}，报工NG数量 : {}",
                    gauge.getGaugeCode(), lowerLimit, gaugeOkNumber, gaugeNgNumber);
            if (total == 0 || lowerLimit == null) {
                continue;
            }
            log.info("冶具 : {} 良率 ：{}", gauge.getGaugeCode(), currentYield);

            if (currentYield < lowerLimit) {
                // 查找上次的告警记录，如果和上次告警记录OK数量和NG数量一致，则不再记录
                GaugeYieldWarningEntity last = gaugeYieldWarningService.getLast(gauge.getGaugeCode());
                if (last != null && last.getCurrentOkCount().equals(gaugeOkNumber)
                        && last.getCurrentNgCount().equals(gaugeNgNumber)) {
                    continue;
                }
                // 增加告警记录
                GaugeYieldWarningEntity gaugeYieldWarningEntity = new GaugeYieldWarningEntity();
                String warnId = idGenerator.generatorEquipmentYieldWarningCode();
                gaugeYieldWarningEntity.setWarningId(warnId);
                gaugeYieldWarningEntity.setGaugeCode(gauge.getGaugeCode());
                gaugeYieldWarningEntity.setGaugeName(gauge.getGaugeName());
                gaugeYieldWarningEntity.setCurrentYield(currentYield);
                gaugeYieldWarningEntity.setYieldLimit(lowerLimit);
                gaugeYieldWarningEntity.setCurrentNgCount(gaugeNgNumber);
                gaugeYieldWarningEntity.setCurrentOkCount(gaugeOkNumber);
                gaugeYieldWarningService.add(gaugeYieldWarningEntity);
            }
        }
    }

    private Integer getCount(List<String> entityList, Integer number, String gaugeCode, boolean flag) {
        // 通过es来查
        List<MaterialProduceReportEntity> list = eSReportRepository.getListByProductionCodeAndReportType(entityList, ReportTypeEnum.SOLDERING.getType(), "extra_info", gaugeCode);
        return CollectionUtils.isNotEmpty(list) ? list.size() : 0;
    }

    private double getYieldRate(Integer okNum, Integer total) {
        if (okNum == 0 || total == null) {
            return 0;
        }
        return NumberUtil.div((float) okNum, (float) total, 4, RoundingMode.HALF_UP) * 100;
    }
}
