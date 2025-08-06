package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.bean.api.resp.MachineTypeOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.BackUpTaskEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.WorkProcedureServicel;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.com.pinai.user.enums.WorkProcedureIsRepeatTypeEnum;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import io.netty.util.concurrent.ScheduledFuture;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * 冶具预警定时任务(统计前一天的数据)
 */
@Component
@Slf4j
public class WorkProcedureWarningStatisticsJobHandler {

    @Resource
    private WorkProcedureWarningStatisticsRepository workProcedureWarningStatisticsRepository;

    @Resource
    private WorkProcedureWarningEmailRepository workProcedureWarningEmailRepository;

    @Resource
    private WorkProcedureServicel workProcedureServicel;

    @Resource
    private ESReportRepository eSReportRepository;


    @Resource
    private JavaMailSender mailSender;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Resource
    private WorkProcedureWarningDayStatisticsRepository workProcedureWarningDayStatisticsRepository;

    @Value("${spring.mail.username}")
    private String from;

    @Value("${scheduled-task-run}")
    private String runFlag;


    // 每天零点到七点每小时执行一次
    @Scheduled(cron = "0 0 0-7 * * ?")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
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
        // 获取今天零点的时间
        LocalDateTime startOfDay = today.atStartOfDay();
        // 获取今天24点的时间
        LocalDateTime endOfDay = today.plusDays(1).atStartOfDay();
        // 将LocalDate转换为Date类型（开始时间 00:00:00）
        ZoneId zoneId = ZoneId.systemDefault();
        Date startOfDayDate = Date.from(startOfDay.atZone(zoneId).toInstant());
        Date endOfDayDate = Date.from(endOfDay.atZone(zoneId).toInstant());
        List<Date> DayCreateTimeInterval = new ArrayList<>();
        List<Date> yesterdayCreateTimeInterval = new ArrayList<>();
        DayCreateTimeInterval.add(startOfDayDate);
        DayCreateTimeInterval.add(endOfDayDate);
        // 获取昨天的LocalDate
        LocalDate yesterday = LocalDate.now().minusDays(1);
        // 将LocalDate转换为Date类型（开始时间 00:00:00）
        Date startOfYesterday = Date.from(yesterday.atStartOfDay(ZoneId.systemDefault()).toInstant());
        // 获取昨天的结束时间（23:59:59.999999999）
        LocalDateTime endOfYesterdayLocalDateTime = yesterday.atTime(23, 59, 59, 999999999);
        Date endOfYesterday = Date.from(endOfYesterdayLocalDateTime.atZone(ZoneId.systemDefault()).toInstant());
        List<Date> createTimeInterval = new ArrayList<>();
        createTimeInterval.add(startOfYesterday);
        createTimeInterval.add(endOfYesterday);
        List<Date> operationTimeInterval = new ArrayList<Date>();
        operationTimeInterval.add(startOfYesterday);
        operationTimeInterval.add(endOfYesterday);
        WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity = new WorkProcedureWarningStatisticsQueryEntity();
        WorkProcedureWarningDayStatisticsQueryEntity workProcedureWarningDayStatisticsQueryEntity = new WorkProcedureWarningDayStatisticsQueryEntity();
        workProcedureWarningStatisticsQueryEntity.setCreateTimeInterval(createTimeInterval);
        //查询每日统计表中是否有昨天的记录，有就删除
        yesterdayCreateTimeInterval.add(startOfYesterday);
        yesterdayCreateTimeInterval.add(endOfYesterday);
        workProcedureWarningDayStatisticsQueryEntity.setCreateTimeInterval(yesterdayCreateTimeInterval);
        List<WorkProcedureWarningDayStatisticsEntity> oldList = workProcedureWarningDayStatisticsRepository.list(workProcedureWarningDayStatisticsQueryEntity);
        if(!CollectionUtil.isEmpty(oldList)){
            for(WorkProcedureWarningDayStatisticsEntity oldEntity:oldList){
                workProcedureWarningDayStatisticsRepository.delByID(oldEntity.getId());

            }
        }
        //获取工序管理中预警工序为‘是’的工序
        List<WorkProcedureOutInfo> workProcedures = workProcedureServicel.workProcedureWarningQueryAll();
        List<WorkProcedureOutInfo> calculateReJudgmentList = new ArrayList<>();//获取预警工序为‘是’,并且需要计算复判的工序
        List<WorkProcedureOutInfo> calculateNotReJudgmentList = new ArrayList<>();//获取预警工序为‘是’,并且不需要计算复判的工序
        List<String> calculateReJudgmentCodes = new ArrayList<>();//获取预警工序为‘是’,并且需要计算复判的工序编码
        List<String> calculateNotReJudgmentCodes = new ArrayList<>();//获取预警工序为‘是’,并且不需要计算复判的工序编码
        for (WorkProcedureOutInfo workProcedure:workProcedures) {
            if(Objects.equals(WorkProcedureIsRepeatTypeEnum.OK.getType(), workProcedure.getCalculateReJudgment())){
                calculateReJudgmentList.add(workProcedure);
                calculateReJudgmentCodes.add(workProcedure.getCode());
            }else{
                calculateNotReJudgmentList.add(workProcedure);
                calculateNotReJudgmentCodes.add(workProcedure.getCode());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);
        //获取所有机种
        List<MachineTypeEntity> machines = machineTypeRepository.allMachineType();
        //根据预警工序获取昨日所有预警工序为‘是’，并且需要计算复判的工序的复判报工
        List<MaterialProduceReportEntity> calculateReJudgmentlist = eSReportRepository.getListByProcedureCodes(calculateReJudgmentCodes,materialProduceReportQueryEntity,true);
        //遍历需要计算复判的工序
        for (WorkProcedureOutInfo calculateReJudgment:calculateReJudgmentList) {
            String calculateReJudgmentCode = calculateReJudgment.getCode();
            //遍历所有机种编码
            for (MachineTypeEntity machine:machines) {
                String machineTypeID = machine.getMachineTypeId();
                double warningValue = 0.00;
                Long allCount = 0L;
                Long okCount = 0L;
                Long ngCount = 0L;
                //获取calculateReJudgmentlist中MaterialProduceReportEntity的machine与之对应的数据集合
                List<MaterialProduceReportEntity> entities = new ArrayList<>();
                List<MaterialProduceReportEntity> okEntities = new ArrayList<>();
                List<MaterialProduceReportEntity> ngEntities = new ArrayList<>();
                //遍历calculateReJudgmentlist
                for (MaterialProduceReportEntity calculateReJudgmentReportEntity:calculateReJudgmentlist) {
                    if(!StringUtils.isNullOrEmpty(machineTypeID)&&machineTypeID.equals(calculateReJudgmentReportEntity.getMachineTypeId())&&calculateReJudgmentCode.equals(calculateReJudgmentReportEntity.getProcedureCode())){
                        entities.add(calculateReJudgmentReportEntity);
                    }
                    if(!StringUtils.isNullOrEmpty(machineTypeID)&&machineTypeID.equals(calculateReJudgmentReportEntity.getMachineTypeId())&&calculateReJudgmentCode.equals(calculateReJudgmentReportEntity.getProcedureCode())&&OkNgEnum.OK.getCode().equals(calculateReJudgmentReportEntity.getResult())){
                        okEntities.add(calculateReJudgmentReportEntity);
                    }
                    if(!StringUtils.isNullOrEmpty(machineTypeID)&&machineTypeID.equals(calculateReJudgmentReportEntity.getMachineTypeId())&&calculateReJudgmentCode.equals(calculateReJudgmentReportEntity.getProcedureCode())&&OkNgEnum.NG.getCode().equals(calculateReJudgmentReportEntity.getResult())){
                        ngEntities.add(calculateReJudgmentReportEntity);
                    }
                }
                allCount = (long) entities.size();
                okCount  = (long) okEntities.size();
                ngCount  = (long) ngEntities.size();
                if (allCount == 0) {
                    warningValue = 0.0;
                } else {
                    // 计算预警值
                    warningValue = (double) okCount / allCount;
                    warningValue = warningValue * 100;

                    // 使用 BigDecimal 将 double 转换为精确到两位小数
                    BigDecimal bd = new BigDecimal(Double.toString(warningValue));
                    bd = bd.setScale(2, RoundingMode.HALF_UP); // 四舍五入到两位小数

                    // 获取精确到两位小数的 double 值
                    warningValue = bd.doubleValue();
                }
                WorkProcedureWarningDayStatisticsEntity workProcedureWarningDayStatisticsEntity = new WorkProcedureWarningDayStatisticsEntity();
                //判断是否有报工数量,有报工数量就加入统计
                if(allCount!=0){
                    //查询该工序该机种预警次数
                    workProcedureWarningStatisticsQueryEntity.setIsWarning(1);
                    workProcedureWarningStatisticsQueryEntity.setCode(calculateReJudgmentCode);
                    workProcedureWarningStatisticsQueryEntity.setMachineCode(machine.getMachineTypeId());
                    List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities = workProcedureWarningStatisticsRepository.list(workProcedureWarningStatisticsQueryEntity);
                    workProcedureWarningDayStatisticsEntity.setCode(calculateReJudgmentCode);
                    workProcedureWarningDayStatisticsEntity.setName(calculateReJudgment.getName());
                    workProcedureWarningDayStatisticsEntity.setMachineCode(machine.getMachineTypeId());
                    workProcedureWarningDayStatisticsEntity.setMachineName(machine.getName());

                    workProcedureWarningDayStatisticsEntity.setWarningCount(workProcedureWarningStatisticsEntities.size());
                    workProcedureWarningDayStatisticsEntity.setOkNumber(okCount);
                    workProcedureWarningDayStatisticsEntity.setNgNumber(ngCount);
                    workProcedureWarningDayStatisticsEntity.setWarningNgValue(100.00 - warningValue);
                    //查询每日统计表中是否有今日创建的该工序与机种的记录，如果有则进行修改，没有则添加
                    workProcedureWarningDayStatisticsQueryEntity.setCreateTimeInterval(DayCreateTimeInterval);
                    workProcedureWarningDayStatisticsQueryEntity.setCode(calculateReJudgmentCode);
                    workProcedureWarningDayStatisticsQueryEntity.setMachineCode(machine.getMachineTypeId());
                    List<WorkProcedureWarningDayStatisticsEntity> list = workProcedureWarningDayStatisticsRepository.list(workProcedureWarningDayStatisticsQueryEntity);
                    if(CollectionUtil.isEmpty(list)){
                        workProcedureWarningDayStatisticsRepository.insertWorkProcedureWarningDayStatistics(workProcedureWarningDayStatisticsEntity);
                    }else{
                        workProcedureWarningDayStatisticsEntity.setId(list.get(0).getId());
                        workProcedureWarningDayStatisticsRepository.edit(workProcedureWarningDayStatisticsEntity);
                    }

                }


            }

        }
        //根据预警工序获取昨日所有预警工序为‘是’，并且不需要计算复判的工序的报工(电测单独算)
        materialProduceReportQueryEntity.setOperationType("1");//报工类型为初判（电测是包括初复判的，只能通过newRecord来区分初复判）
        //isNewRecord不为true,operationType为1，结果集包含（只有初判的初判，有复判的初判）
        List<MaterialProduceReportEntity> calculateNotReJudgmentlist = eSReportRepository.getListByProcedureCodes(calculateNotReJudgmentCodes,materialProduceReportQueryEntity,false);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.RESISTOR.getType());
        materialProduceReportQueryEntity.setNewRecord(0);
        //获取电测报工有复判的初判报工集合,剩余的即是没有复判的电测初判报工
        List<MaterialProduceReportEntity> calculateNotReJudgmentResistantlist = eSReportRepository.getListByProcedureCodes(calculateNotReJudgmentCodes,materialProduceReportQueryEntity,false);
        //遍历calculateNotReJudgmentResistantlist，获取报工序列号集合
        List<String> codes = new ArrayList<>();
        for (MaterialProduceReportEntity calculateNotReJudgmentResistant:calculateNotReJudgmentResistantlist) {
            codes.add(calculateNotReJudgmentResistant.getMaterialProductionCode());
        }
        //遍历calculateNotReJudgmentAllResistantlist，筛选出电测的所有初判报工
        for (MaterialProduceReportEntity calculateNotReJudgmentReport:calculateNotReJudgmentlist) {
            if(codes.contains(calculateNotReJudgmentReport.getMaterialProductionCode())&&calculateNotReJudgmentReport.getNewRecord()){
                //如果有复判的初判报工集合的序列号中包含该报工序列号，并且是最新记录，则该报工为该序列好的复判报工，从集合中删除
                calculateNotReJudgmentlist.remove(calculateNotReJudgmentReport);
            }

        }
        //遍历不需要计算复判的工序
        for (WorkProcedureOutInfo calculateReJudgment:calculateNotReJudgmentList) {
            String calculateReJudgmentCode = calculateReJudgment.getCode();
            //遍历所有机种编码
            for (MachineTypeEntity machine:machines) {
                String machineTypeID = machine.getMachineTypeId();
                double warningValue = 0.00;
                Long allCount = 0L;
                Long okCount = 0L;
                Long ngCount = 0L;
                //获取calculateNotReJudgmentlist中MaterialProduceReportEntity的machine与之对应的数据集合
                List<MaterialProduceReportEntity> entities = new ArrayList<>();
                List<MaterialProduceReportEntity> okEntities = new ArrayList<>();
                List<MaterialProduceReportEntity> ngEntities = new ArrayList<>();
                //遍历calculateNotReJudgmentlist
                for (MaterialProduceReportEntity calculateReJudgmentReportEntity:calculateNotReJudgmentlist) {
                    //判断报工类型是否是电测
                    if(ReportTypeEnum.RESISTOR.getType().equals(calculateReJudgmentReportEntity.getReportType())){
                        //如果是电测报工，查看

                    }
                    if(!StringUtils.isNullOrEmpty(machineTypeID)&&machineTypeID.equals(calculateReJudgmentReportEntity.getMachineTypeId())&&calculateReJudgmentCode.equals(calculateReJudgmentReportEntity.getProcedureCode())){
                        entities.add(calculateReJudgmentReportEntity);
                    }
                    if(!StringUtils.isNullOrEmpty(machineTypeID)&&machineTypeID.equals(calculateReJudgmentReportEntity.getMachineTypeId())&&calculateReJudgmentCode.equals(calculateReJudgmentReportEntity.getProcedureCode())&&OkNgEnum.OK.getCode().equals(calculateReJudgmentReportEntity.getResult())){
                        okEntities.add(calculateReJudgmentReportEntity);
                    }
                    if(!StringUtils.isNullOrEmpty(machineTypeID)&&machineTypeID.equals(calculateReJudgmentReportEntity.getMachineTypeId())&&calculateReJudgmentCode.equals(calculateReJudgmentReportEntity.getProcedureCode())&&OkNgEnum.NG.getCode().equals(calculateReJudgmentReportEntity.getResult())){
                        ngEntities.add(calculateReJudgmentReportEntity);
                    }
                }
                allCount = (long) entities.size();
                okCount  = (long) okEntities.size();
                ngCount  = (long) ngEntities.size();
                if (allCount == 0) {
                    warningValue = 0.0;
                } else {
                    // 计算预警值
                    warningValue = (double) okCount / allCount;
                    warningValue = warningValue * 100;

                    // 使用 BigDecimal 将 double 转换为精确到两位小数
                    BigDecimal bd = new BigDecimal(Double.toString(warningValue));
                    bd = bd.setScale(2, RoundingMode.HALF_UP); // 四舍五入到两位小数

                    // 获取精确到两位小数的 double 值
                    warningValue = bd.doubleValue();
                }
                WorkProcedureWarningDayStatisticsEntity workProcedureWarningDayStatisticsEntity = new WorkProcedureWarningDayStatisticsEntity();
                //判断是否有报工数量,有报工数量就加入统计
                if(allCount!=0){
                    //查询该工序该机种预警次数
                    workProcedureWarningStatisticsQueryEntity.setIsWarning(1);
                    workProcedureWarningStatisticsQueryEntity.setCode(calculateReJudgmentCode);
                    workProcedureWarningStatisticsQueryEntity.setMachineCode(machine.getMachineTypeId());
                    List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities = workProcedureWarningStatisticsRepository.list(workProcedureWarningStatisticsQueryEntity);
                    workProcedureWarningDayStatisticsEntity.setCode(calculateReJudgmentCode);
                    workProcedureWarningDayStatisticsEntity.setName(calculateReJudgment.getName());
                    workProcedureWarningDayStatisticsEntity.setMachineCode(machine.getMachineTypeId());
                    workProcedureWarningDayStatisticsEntity.setMachineName(machine.getName());

                    workProcedureWarningDayStatisticsEntity.setWarningCount(workProcedureWarningStatisticsEntities.size());
                    workProcedureWarningDayStatisticsEntity.setOkNumber(okCount);
                    workProcedureWarningDayStatisticsEntity.setNgNumber(ngCount);
                    workProcedureWarningDayStatisticsEntity.setWarningNgValue(100.00 - warningValue);
                    //查询每日统计表中是否有今日创建的该工序与机种的记录，如果有则进行修改，没有则添加
                    workProcedureWarningDayStatisticsQueryEntity.setCreateTimeInterval(DayCreateTimeInterval);
                    workProcedureWarningDayStatisticsQueryEntity.setCode(calculateReJudgmentCode);
                    workProcedureWarningDayStatisticsQueryEntity.setMachineCode(machine.getMachineTypeId());
                    List<WorkProcedureWarningDayStatisticsEntity> list = workProcedureWarningDayStatisticsRepository.list(workProcedureWarningDayStatisticsQueryEntity);
                    if(CollectionUtil.isEmpty(list)){
                        workProcedureWarningDayStatisticsRepository.insertWorkProcedureWarningDayStatistics(workProcedureWarningDayStatisticsEntity);
                    }else{
                        workProcedureWarningDayStatisticsEntity.setId(list.get(0).getId());
                        workProcedureWarningDayStatisticsRepository.edit(workProcedureWarningDayStatisticsEntity);
                    }

                }


            }

        }

    }


}
