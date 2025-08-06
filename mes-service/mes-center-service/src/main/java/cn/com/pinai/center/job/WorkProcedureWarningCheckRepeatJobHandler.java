package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.BackUpTaskEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.WorkProcedureServicel;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.com.pinai.user.enums.WorkProcedureIsRepeatTypeEnum;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 报工复盘删除定时任务(查找24 小时内修改过的数据，并把复判数据删除)
 */
@Component
@Slf4j
public class WorkProcedureWarningCheckRepeatJobHandler {

    @Resource
    private WorkProcedureWarningStatisticsRepository workProcedureWarningStatisticsRepository;

    @Resource
    private WorkProcedureWarningEmailRepository workProcedureWarningEmailRepository;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private WorkProcedureServicel workProcedureServicel;

    @Resource
    private ESReportRepository eSReportRepository;


    @Resource
    private JavaMailSender mailSender;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Value("${spring.mail.username}")
    private String from;

    @Value("${scheduled-task-run}")
    private String runFlag;

    @Value("${backup-task-run}")
    private String backupFlag;


    // 每天17点开始执行一次
    @Scheduled(cron = "0 0 17 * * ?")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)&& BackUpTaskEnum.BACK_UP_TASK_TRUE.getValue().equals(backupFlag)) {
                this.exec();
            }
        } catch (Exception e) {
            log.error("检查良率预警配置信息异常", e);
        }
    }

    private void exec() throws MessagingException {
        //查询数据统计表昨日数据
        // 获取当前日期
        LocalDate today = LocalDate.now();
        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();
        // 计算24小时前的时间
        LocalDateTime twentyFourHoursAgo = now.minus(24, ChronoUnit.HOURS);
        // 将LocalDateTime转换为Date
        ZoneId zoneId = ZoneId.systemDefault();
        Date nowDate = Date.from(now.atZone(zoneId).toInstant());
        Date twentyFourHoursAgoDate = Date.from(twentyFourHoursAgo.atZone(zoneId).toInstant());
        List<Date> updateTimeInterval = new ArrayList<Date>();
        updateTimeInterval.add(twentyFourHoursAgoDate);
        updateTimeInterval.add(nowDate);
        //获取工序管理中预警工序为‘是’的工序
        List<WorkProcedureOutInfo> workProcedures = workProcedureServicel.workProcedureWarningQueryAll();
        //遍历预警工序
        for (WorkProcedureOutInfo out: workProcedures) {
            String procedureCode = out.getCode();//预警工序编码
            Integer calculateReJudgment = out.getCalculateReJudgment();//是否计算复判
            MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
            materialProduceReportQueryEntity.setProcedureCode(procedureCode);
            materialProduceReportQueryEntity.setUpdateTimeInterval(updateTimeInterval);
            //判断该工序是否需要计算复判,不需要计算复判的报工，将24h内修改过初判的复盘数据删除
            if(!Objects.equals(WorkProcedureIsRepeatTypeEnum.OK.getType(), calculateReJudgment)){
                materialProduceReportQueryEntity.setOperationType("1");
                materialProduceReportQueryEntity.setResult(OkNgEnum.OK.getCode());
                //获取该工序24h内修改过的报工数据
                List<MaterialProduceReportEntity> entities = eSReportRepository.queryList(materialProduceReportQueryEntity,false,false,false);
                //遍历修改过的报工数据，查询是否有复盘记录
                for (MaterialProduceReportEntity entity: entities) {
                    //判断该工序是否是电测
                    if(!CollectionUtils.isEmpty(entities)&& ReportTypeEnum.RESISTOR.getType().equals(entities.get(0).getReportType())){
                        //查询该报工是否有复判
                        MaterialProduceReportQueryEntity queryEntity = new MaterialProduceReportQueryEntity();
                        queryEntity.setProcedureCode(procedureCode);
                        queryEntity.setMaterialProductionCode(entity.getMaterialProductionCode());
                        queryEntity.setOperationType("1");
                        queryEntity.setNewRecord(0);
                        MaterialProduceReportEntity materialProduceReportEntity = eSReportRepository.getOldOne(queryEntity);
                        queryEntity.setNewRecord(1);
                        MaterialProduceReportEntity materialProduceReportEntityNew = eSReportRepository.getOne(queryEntity);
                        //如果有复判，则删除复盘数据
                        if(!ObjectUtil.isNull(materialProduceReportEntity)&&!ObjectUtil.isNull(materialProduceReportEntityNew)){
                            entity.setNewRecord(true);
                            materialProduceReportRepository.deleteByMaterialProductionCode(materialProduceReportEntityNew.getReportId(),materialProduceReportEntityNew.getMaterialProductionCode());
                        }
                        materialProduceReportRepository.editDataB(entity);

                    }else{
                        //查询该报工是否有复判
                        MaterialProduceReportQueryEntity queryEntity = new MaterialProduceReportQueryEntity();
                        queryEntity.setProcedureCode(procedureCode);
                        queryEntity.setMaterialProductionCode(entity.getMaterialProductionCode());
                        queryEntity.setNewRecord(1);
                        queryEntity.setOperationType("2");
                        MaterialProduceReportEntity materialProduceReportEntity = eSReportRepository.getOne(queryEntity);
                        //如果有复判，则删除复盘数据
                        if(!ObjectUtil.isNull(materialProduceReportEntity)){
                            entity.setNewRecord(true);
                            materialProduceReportRepository.deleteByMaterialProductionCode(materialProduceReportEntity.getReportId(),materialProduceReportEntity.getMaterialProductionCode());
                        }
                        materialProduceReportRepository.editDataB(entity);
                    }
                }
            }
        }
    }
}
