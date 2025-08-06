package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.ShutdownCleanMaterialEquipmentRepository;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.hutool.core.collection.CollUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * 每隔一分钟
 * 检查设备停机状态
 */
@Component
@Slf4j
public class ShutdownCleanMaterialEquipmentJonHandler {

    @Resource
    private ShutdownCleanMaterialEquipmentRepository repository;

    @Value("${scheduled-task-run}")
    private String runFlag;

    @Scheduled(cron = "0 * * * * ?")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                // 查询所有停机状态为1的记录
                List<ShutdownCleanMaterialEquipmentEntity> list = repository.allShutdownEquipment();
                if (CollUtil.isNotEmpty(list)) {
                    Date nowTime = new Date();
                    for (ShutdownCleanMaterialEquipmentEntity entity : list) {
                        if (entity.getEndTime().compareTo(nowTime) < 0) {
                            // 代表停机时间早于当前时间
                            // 更新停机状态为0
                            boolean result = repository.updateStatusByEquipmentId(entity.getEquipmentId(), YesOrNotEnum.NOT.getStatus());
                            log.info("开始重置设备停机状态：{} , 重置结果 {}", entity.getEquipmentId(), result);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("重置设备停机状态异常", e);
        }
    }
}
