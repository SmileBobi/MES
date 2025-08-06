package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.EquipmentYieldWarningEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.YieldWarnDetailEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.center.service.EquipmentYieldWarningService;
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
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 激光焊接预警定时任务
 */
/*@Component*/
@Slf4j
public class RecordLaserYieldJobHandler {

    @Resource
    private EquipmentServiceI equipmentServiceI;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private EquipmentYieldWarningService equipmentYieldWarningService;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private ESReportRepository eSReportRepository;


    @Value("${scheduled-task-run}")
    private String runFlag;

    // 第一次 一分钟后执行 周期2小时
    @Scheduled(cron = "0 0 0,2,4,6,8,10,12,14,16,18,20,22 * * ? ")
    public void doHandler() {
        try {
            if(ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)){
                this.exec();
            }
        } catch (Exception e) {
            log.error("记录激光焊接良率异常", e);
        }
    }

    private void exec() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime towHoursAgo = now.minusHours(2);
        // 获取所有可用（已审核）的激光焊接设备
        List<EquipmentEntity> laserEntityList = equipmentServiceI.listLaserWeldAvailable();
        // 获取某个时间段CCD过站的所有产品
        List<MaterialProduceReportEntity> entityList = materialProduceReportRepository.listByReportType(ReportTypeEnum.CCD.getType(), DateHelper.asDate(towHoursAgo), DateHelper.asDate(now));
        // 筛选CCD过站产品OK的数据
        List<String> entityOkList = entityList.stream().filter(X -> X.getResult() == 1).map(MaterialProduceReportEntity::getMaterialProductionCode).collect(Collectors.toList());
        // 筛选CCD过站产品NG的数据
        List<String> entityNgList = entityList.stream().filter(X -> X.getResult() == 0).map(MaterialProduceReportEntity::getMaterialProductionCode).collect(Collectors.toList());
        // 统计OK的激光焊接设备的数量
        Integer okNumber = 0;
        // 统计NG的激光焊接设备的数量
        Integer ngNumber = 0;
        // 总数
        Integer total = 0;
        for (EquipmentEntity equipment : laserEntityList) {
            okNumber = getCount(entityOkList, okNumber, equipment.getEquipmentId(),true);
            ngNumber = getCount(entityNgList, ngNumber, equipment.getEquipmentId(),false);
            total = okNumber + ngNumber;
            // 计算设备当前良率
            Integer currentYield = (int) getYieldRate(okNumber, total);
            log.info("激光焊接设备 : {}，当前良率预警下限 : {}，报工OK数量 : {}，报工NG数量 : {}",
                    equipment.getEquipmentId(), equipment.getLowerLimit(), okNumber, ngNumber);
            if (total == 0 || equipment.getLowerLimit() == null) {
                continue;
            }
            log.info("激光焊接设备 : {} 良率 ：{}", equipment.getEquipmentId(), currentYield);
            // 获取设备良率告警值
            Integer lowerLimit = equipment.getLowerLimit();
            if (currentYield < lowerLimit) {
                EquipmentYieldWarningEntity equipmentYieldWarningEntity = new EquipmentYieldWarningEntity();
                // 生成序列号
                String warnId = idGenerator.generatorEquipmentYieldWarningCode();
                equipmentYieldWarningEntity.setWarningId(warnId);
                equipmentYieldWarningEntity.setEquipmentId(equipment.getEquipmentId());
                equipmentYieldWarningEntity.setEquipmentName(equipment.getName());
                equipmentYieldWarningEntity.setCurrentYield(currentYield);
                equipmentYieldWarningEntity.setYieldLimit(equipment.getLowerLimit() * 100);
                equipmentYieldWarningEntity.setCurrentNgCount(ngNumber);
                equipmentYieldWarningEntity.setCurrentOkCount(okNumber);
                equipmentYieldWarningEntity.setReportType(ReportTypeEnum.LASER.getType());
                equipmentYieldWarningService.add(equipmentYieldWarningEntity);
            }
        }
    }

    /**
     *
     * @param entityList ok/ng materialCode list
     * @param number ok/ng number count
     * @param equipmentId item in equipment list
     * @param flag ok/ng
     * @return
     */
    private Integer getCount(List<String> entityList, Integer number, String equipmentId,boolean flag) {
        List<MaterialProduceReportEntity> list = eSReportRepository.getListByProductionCodeAndReportType(entityList, ReportTypeEnum.LASER.getType(), "equipment_id", equipmentId);
        return CollectionUtils.isNotEmpty(list) ? list.size() : 0;
    }

    private double getYieldRate(Integer okNum, Integer total) {
        if (okNum == 0 || total == null) {
            return 0;
        }
        return NumberUtil.div((float) okNum, (float) total, 4, RoundingMode.HALF_UP) * 100;
    }
}
