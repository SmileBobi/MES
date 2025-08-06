package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.ReportCensusEntity;
import cn.com.pinai.center.bean.entity.ReportCensusQueryEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.center.service.EquipmentYieldWarningService;
import cn.com.pinai.service.helper.IdGenerator;
import cn.hutool.core.util.NumberUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

/**
 * CCD预警定时任务
 */
/*@Component*/
@Slf4j
public class RecordEquipYieldJobHandler {

    @Resource
    private EquipmentServiceI equipmentServiceI;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private EquipmentYieldWarningService equipmentYieldWarningService;
    @Resource
    private IdGenerator idGenerator;

    @Value("${scheduled-task-run}")
    private String runFlag;

    // 第一次 一分钟后执行 周期5分钟
    @Scheduled(cron = "0 0 0,2,4,6,8,10,12,14,16,18,20,22 * * ? ")
    public void doHandler() {
        try {
            if(ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)){
                this.exec();
            }
        } catch (Exception e) {
            log.error("记录设备良率异常", e);
        }
    }

    private void exec() {
        // XxlJobHelper.log("开始统计设备良率");
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime towHoursAgo = now.minusHours(2);
        // 获取所有可用（已审核）设备
        List<EquipmentEntity> entityList = equipmentServiceI.listAvailable();
        for (EquipmentEntity equipment : entityList) {
            // 获取设备OK数量和NG数量
            ReportCensusQueryEntity queryEntity = new ReportCensusQueryEntity();
            queryEntity.setEquipmentId(equipment.getEquipmentId());
            queryEntity.setStartTime(towHoursAgo);
            queryEntity.setEndTime(now);
            ReportCensusEntity entity = materialProduceReportRepository.getReportCensus(queryEntity);
            int okNum = entity.getOkNum();
            int ngNum = entity.getNgNum();
            double yieldRate = getYieldRate(okNum,ngNum);

            log.info("CCD设备 : {}，当前良率预警下限 : {}，报工OK数量 : {}，报工NG数量 : {}",
                    equipment.getEquipmentId(), equipment.getLowerLimit(),
                    okNum, ngNum);
            if ((okNum+ngNum) == 0 || equipment.getLowerLimit() == null) {
                continue;
            }
            log.info("CCD设备 : {} 良率 ：{}", equipment.getEquipmentId(), yieldRate);
            // 获取设备良率告警值
            Integer lowerLimit = equipment.getLowerLimit();
            if (yieldRate < lowerLimit) {
                // 查找上次的告警记录，如果和上次告警记录OK数量和NG数量一致，则不再记录
                EquipmentYieldWarningEntity last = equipmentYieldWarningService.getLast(equipment.getEquipmentId());
                if (last != null && last.getCurrentOkCount().equals(okNum)
                        && last.getCurrentNgCount().equals(ngNum)) {
                    continue;
                }
                // 增加告警记录
                EquipmentYieldWarningEntity equipmentYieldWarningEntity = new EquipmentYieldWarningEntity();
                String warnId = idGenerator.generatorEquipmentYieldWarningCode();
                equipmentYieldWarningEntity.setWarningId(warnId);
                equipmentYieldWarningEntity.setEquipmentId(equipment.getEquipmentId());
                equipmentYieldWarningEntity.setEquipmentName(equipment.getName());
                equipmentYieldWarningEntity.setCurrentYield((int) (yieldRate* 100));
                equipmentYieldWarningEntity.setYieldLimit(equipment.getLowerLimit() * 100);
                equipmentYieldWarningEntity.setCurrentNgCount(okNum);
                equipmentYieldWarningEntity.setCurrentOkCount(ngNum);
                equipmentYieldWarningEntity.setReportType(ReportTypeEnum.CCD.getType());
                equipmentYieldWarningService.add(equipmentYieldWarningEntity);
            }
        }
    }

    public double getYieldRate(int okNum,int ngNum) {
        int total = okNum + ngNum;
        if (okNum == 0 || total == 0) {
            return 0;
        }
        return NumberUtil.div((float) okNum, (float) total, 4, RoundingMode.HALF_UP);
    }

}
