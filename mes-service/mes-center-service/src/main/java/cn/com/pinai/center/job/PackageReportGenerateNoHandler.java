package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.sequence.repository.SequenceRepository;
import cn.hutool.core.collection.CollUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 包装报工生成流水号生成处理程序
 *
 * @author pinai
 * @date 2022/04/20
 */
@Component
@Slf4j
public class PackageReportGenerateNoHandler {

    @Resource
    private SequenceRepository sequenceRepository;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    private static final String RESET_NAME = "package_code_";

    @Scheduled(cron = "0 0 8 ? * *")
    public void doHandler() {
        try {
            List<MachineTypeEntity> machineTypes = machineTypeRepository.allMachineType();
            if (CollUtil.isNotEmpty(machineTypes)) {
                for (MachineTypeEntity machineType : machineTypes) {
                    String name = RESET_NAME + machineType.getName();
                    boolean result = sequenceRepository.resetVal(name);
                    log.info("开始清除包装业务号：{} , 重置结果 {}", name, result);
                }
            }
        } catch (Exception e) {
            log.error("清除箱号异常", e);
        }
    }
}
