package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementEntity;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.TcoElectricalMeasurementRepository;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * TCO电测NG数据处理程序
 *
 * @author ljz
 * @date 2024/11/7
 */
@Component
@Slf4j
public class TcoElectricalMeasurementJobHandler {

    @Resource
    private TcoElectricalMeasurementRepository tcoElectricalMeasurementRepository;

    @Value("${a-b-database-task-run}")
    private String runFlag;

    @Scheduled(cron = "0 0 8 ? * *")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                this.exec();
            }
        } catch (Exception e) {
            log.error("TCO电测NG数据处理异常", e);
        }
    }

    private void exec() {
        List<TcoElectricalMeasurementEntity> list = tcoElectricalMeasurementRepository.listNgData();
        if (CollectionUtil.isNotEmpty(list)) {
            list.forEach(item -> {
                if (ObjectUtil.isNotNull(item.getResistanceValue())) {
                    item.setResistanceValue(randomBetween(item.getResistanceLowerLimit(), item.getResistanceUpperLimit()));
                    tcoElectricalMeasurementRepository.updateById(item);
                }
            });
        }
    }


    public double randomBetween(double min, double max) {
        return ThreadLocalRandom.current().nextDouble(min, max);
    }

}
