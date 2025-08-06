package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.GaugeMaintenanceWarningRepository;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.GaugeYieldWarningService;
import cn.com.pinai.core.constant.MaintenanceWarningEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.service.helper.IdGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 冶具保养预警定时任务
 */
@Component
@Slf4j
public class RecordGaugeMaintenanceJobHandler {

    @Resource
    private GaugeRepository gaugeRepository;
    @Resource
    private GaugeMaintenanceWarningRepository gaugeMaintenanceWarningRepository;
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


    @Scheduled(cron = "0 0 * * * *")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                this.exec();
            }
        } catch (Exception e) {
            log.error("记录冶具维修预警异常", e);
        }
    }

    private void exec() {
        //获取所有维修中治具
        GaugeQueryEntity gaugeQueryEntity = new GaugeQueryEntity();
        gaugeQueryEntity.setGaugeStatus(6);
        List<GaugeEntity> gaugeList = gaugeRepository.list(gaugeQueryEntity);
        List<GaugeEntity> warningGaugeList = new ArrayList<GaugeEntity>();
        List<String> warningGaugeCodes = new ArrayList<String>();
        for (GaugeEntity gaugeEntity: gaugeList) {
            if(!UpkeepEnum.SCRAP.getStatus().equals(gaugeEntity.getStatus())) {
                Date maintenanceStartTime = gaugeEntity.getMaintenanceStartTime();
                //计算当前时间距离开始维修时间时长
                long timeDifference = 0L;
                if (maintenanceStartTime != null) {
                    timeDifference = getTime(maintenanceStartTime);
                }
                long millisecondsInTwoHours = 2 * 60 * 60 * 1000; // 两小时的毫秒数
                if (timeDifference >= millisecondsInTwoHours) {
                    //计算超越时长
                    long millisecondsDifference = timeDifference - millisecondsInTwoHours; // 与两小时的毫秒时间差
                    // 计算超出两小时的小时数并向上取整
                    long hoursDifference = (long) Math.ceil((double) millisecondsDifference / (60 * 60 * 1000));
                    // 将小时数转换为整数类型
                    int result = (int) hoursDifference;
                    gaugeEntity.setTimeoutDuration(result);
                    warningGaugeCodes.add(gaugeEntity.getGaugeCode());
                    warningGaugeList.add(gaugeEntity);
                }
            }

        }
        //查询治具维修预警表中的预警中记录
        List<GaugeMaintenanceWarningEntity> GaugeMaintenanceWarningEntities = new ArrayList<GaugeMaintenanceWarningEntity>();
        GaugeMaintenanceWarningEntities = gaugeMaintenanceWarningRepository.warningList();
        List<String> GaugeMaintenanceWarningGaugeCodes = new ArrayList<String>();
        //获取所有预警中的记录的治具编码
        for (GaugeMaintenanceWarningEntity gaugeMaintenanceWarningEntity: GaugeMaintenanceWarningEntities) {
            GaugeMaintenanceWarningGaugeCodes.add(gaugeMaintenanceWarningEntity.getGaugeCode());
        }
        //预警中不在本次统计中的状态修改为已完成
        for (GaugeMaintenanceWarningEntity gaugeMaintenanceWarningEntity: GaugeMaintenanceWarningEntities) {
            if(!warningGaugeCodes.contains(gaugeMaintenanceWarningEntity.getGaugeCode())){
                gaugeMaintenanceWarningRepository.updateStatus(gaugeMaintenanceWarningEntity.getGaugeCode());
            }
        }
        //预警中和本次统计的重复的更新当前超时时长和预警时间
        for (GaugeMaintenanceWarningEntity gaugeMaintenanceWarningEntity: GaugeMaintenanceWarningEntities) {
            if(warningGaugeCodes.contains(gaugeMaintenanceWarningEntity.getGaugeCode())){
                for (GaugeEntity gaugeEntity: warningGaugeList) {
                    gaugeMaintenanceWarningRepository.updateTime(gaugeEntity.getGaugeCode(),gaugeEntity.getTimeoutDuration());
                }
            }
        }
        //剩余数据新生成预警记录
        for (GaugeEntity gauge: warningGaugeList) {
            GaugeMaintenanceWarningEntity gaugeMaintenanceWarningEntityLast = new GaugeMaintenanceWarningEntity();
            if(!GaugeMaintenanceWarningGaugeCodes.contains(gauge.getGaugeCode())){
                gaugeMaintenanceWarningEntityLast.setGaugeCode(gauge.getGaugeCode());
                gaugeMaintenanceWarningEntityLast.setGaugeName(gauge.getGaugeName());
                gaugeMaintenanceWarningEntityLast.setTimeoutDuration(gauge.getTimeoutDuration());
                gaugeMaintenanceWarningEntityLast.setMaintenanceStartTime(gauge.getMaintenanceStartTime());
                gaugeMaintenanceWarningEntityLast.setStatus(MaintenanceWarningEnum.FAIL.getStatus());
                gaugeMaintenanceWarningEntityLast.setWarningTime(new Date());
                gaugeMaintenanceWarningRepository.add(gaugeMaintenanceWarningEntityLast);
            }

        }

    }

    private Long getTime(Date maintenanceStartTime) {
        // 获取当前时间
        Date currentTime = new Date();

        // 计算时间差（单位：毫秒）
        long timeDifference = currentTime.getTime() - maintenanceStartTime.getTime();

        return timeDifference;
    }
}
