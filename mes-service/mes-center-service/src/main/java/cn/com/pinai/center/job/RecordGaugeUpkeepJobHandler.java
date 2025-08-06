package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.GaugeUpkeepWarningRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.GaugeYieldWarningService;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.core.constant.UpkeepWarningEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.StringUtils;
import cn.com.pinai.service.helper.IdGenerator;
import cn.hutool.core.util.NumberUtil;
import io.netty.util.internal.StringUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 冶具保养预警定时任务
 */
@Component
@Slf4j
public class RecordGaugeUpkeepJobHandler {

    @Resource
    private GaugeRepository gaugeRepository;
    @Resource
    private GaugeUpkeepWarningRepository gaugeUpkeepWarningRepository;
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

    @PostConstruct
    @Scheduled(cron = "0 0 */8 * * *")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                this.exec();
            }
        } catch (Exception e) {
            log.error("记录冶具保养预警异常", e);
        }
    }

    private void exec() {
        //获取所有治具
        List<GaugeEntity> gaugeList = gaugeRepository.queryNoScrapGauges();
        List<GaugeEntity> warningGaugeList = new ArrayList<GaugeEntity>();
        //所有达到阈值治具的治具编码
        List<String> warningGaugeCodes = new ArrayList<String>();
        //收集所有达到阈值治具的当前阈值
        List<GaugeUpkeepWarningEntity> GaugeUpkeepEntities = new ArrayList<GaugeUpkeepWarningEntity>();
        //计算所有治具的当前阈值并与预警阈值比较,获取预警治具
        for (GaugeEntity gaugeEntity: gaugeList) {
                GaugeUpkeepWarningEntity gaugeUpkeepWarningEntityZero = new GaugeUpkeepWarningEntity();
                //获取当前使用次数
                Long useCount = gaugeEntity.getUseCount();
                //获取保养周期
                Long maintainCycle = gaugeEntity.getMaintainCycle();
                //获取上次保养次数
                Long lastMaintainCount = gaugeEntity.getLastMaintainCount();
                int currentThreshold = getCurrentThreshold(useCount, maintainCycle, lastMaintainCount);
                //当前阈值与保养阈值比较，大于等于保养阈值取出
                if (gaugeEntity.getMaintenanceWarningThreshold() != null && currentThreshold >= gaugeEntity.getMaintenanceWarningThreshold()) {
                    gaugeUpkeepWarningEntityZero.setGaugeCode(gaugeEntity.getGaugeCode());
                    gaugeUpkeepWarningEntityZero.setCurrentThreshold(currentThreshold);
                    GaugeUpkeepEntities.add(gaugeUpkeepWarningEntityZero);
                    warningGaugeList.add(gaugeEntity);
                    warningGaugeCodes.add(gaugeEntity.getGaugeCode());
                }

        }
        //查询预警中的记录
        GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity = new GaugeUpkeepWarningQueryEntity();
        gaugeUpkeepWarningQueryEntity.setStatus(UpkeepWarningEnum.FAIL.getStatus());
        List<GaugeUpkeepWarningEntity> GaugeUpkeepWarningEntities = gaugeUpkeepWarningRepository.list(gaugeUpkeepWarningQueryEntity);
        List<String> GaugeUpkeepWarningGaugeCodes = new ArrayList<String>();
        //获取所有预警中的记录的治具编码
        for (GaugeUpkeepWarningEntity gaugeUpkeepWarning: GaugeUpkeepWarningEntities) {
            GaugeUpkeepWarningGaugeCodes.add(gaugeUpkeepWarning.getGaugeCode());
        }
        //将预警中记录与预警治具比较，预警中不在本次统计中的状态修改为已保养
        for (GaugeUpkeepWarningEntity gaugeUpkeepWarningEntityOne: GaugeUpkeepWarningEntities) {
            if(!warningGaugeCodes.contains(gaugeUpkeepWarningEntityOne.getGaugeCode())){
                gaugeUpkeepWarningRepository.updateStatus(gaugeUpkeepWarningEntityOne.getGaugeCode(),UpkeepWarningEnum.SUCCEED.getStatus());
            }

        }
        //预警中和本次统计的重复的更新当前阈值和预警时间
        for (GaugeUpkeepWarningEntity gaugeUpkeepWarningEntityTwo: GaugeUpkeepWarningEntities) {
            if(warningGaugeCodes.contains(gaugeUpkeepWarningEntityTwo.getGaugeCode())){
                for (GaugeUpkeepWarningEntity gaugeUpkeepWarningEntityThree: GaugeUpkeepEntities) {
                        if(gaugeUpkeepWarningEntityTwo.getGaugeCode().equals(gaugeUpkeepWarningEntityThree.getGaugeCode())){
                            gaugeUpkeepWarningRepository.updateCurrentThreshold(gaugeUpkeepWarningEntityThree.getGaugeCode(),gaugeUpkeepWarningEntityThree.getCurrentThreshold());

                        }
                }
            }

        }
        //剩余数据新生成预警记录
        for (GaugeEntity gauge: warningGaugeList) {
            GaugeUpkeepWarningEntity gaugeUpkeepWarningEntityFour = new GaugeUpkeepWarningEntity();
            if(!GaugeUpkeepWarningGaugeCodes.contains(gauge.getGaugeCode())){
                gaugeUpkeepWarningEntityFour.setGaugeCode(gauge.getGaugeCode());
                gaugeUpkeepWarningEntityFour.setGaugeName(gauge.getGaugeName());
                gaugeUpkeepWarningEntityFour.setWarningThreshold(gauge.getMaintenanceWarningThreshold());
                for (GaugeUpkeepWarningEntity gaugeUpkeepWarningEntityFive: GaugeUpkeepEntities) {
                    if(gauge.getGaugeCode().equals(gaugeUpkeepWarningEntityFive.getGaugeCode())){
                        gaugeUpkeepWarningEntityFour.setCurrentThreshold(gaugeUpkeepWarningEntityFive.getCurrentThreshold());
                    }
                }
                gaugeUpkeepWarningEntityFour.setStatus(UpkeepWarningEnum.FAIL.getStatus());
                gaugeUpkeepWarningEntityFour.setWarningTime(new Date());
                gaugeUpkeepWarningEntityFour.setCategory(gauge.getCategory());
                gaugeUpkeepWarningRepository.add(gaugeUpkeepWarningEntityFour);
            }

        }

    }

    private int getCurrentThreshold(Long useCount, Long maintainCycle,Long lastMaintainCount) {
        // 参数检查，确保参数不为 null
        if (useCount == null) {
            useCount = 0L;
        }
        if (maintainCycle == null) {
            maintainCycle = 0L;
        }
        if (lastMaintainCount == null) {
            lastMaintainCount = 0L;
        }

        // 如果 maintainCycle 为零，则返回一个默认值或抛出异常
        if (maintainCycle == 0L) {
            // 返回一个默认值 0 或抛出异常
            return 0;
        }

        // 如果 useCount 小于等于 lastMaintainCount，则返回一个默认值
        if ((useCount - lastMaintainCount) <= 0L) {
            return 0;
        }
        // 计算当前阈值
        double threshold = (double) (useCount - lastMaintainCount) / maintainCycle;

        // 将结果乘以10000，并转换为整数
        return (int) (threshold * 100);
    }
}
