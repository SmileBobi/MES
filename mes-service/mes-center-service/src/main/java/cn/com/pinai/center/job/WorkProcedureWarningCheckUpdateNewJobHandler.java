
package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.BackUpTaskEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.WorkProcedureServicel;
import cn.com.pinai.center.service.WorkProcedureWarningConfigService;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureWarningConfigOutInfo;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.com.pinai.user.enums.WorkProcedureIsRepeatTypeEnum;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.CronTrigger;

import javax.annotation.Resource;
import javax.mail.internet.MimeMessage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


/**
 * 冶具预警定时任务
 */

@Configuration
@EnableScheduling
@Slf4j
public class WorkProcedureWarningCheckUpdateNewJobHandler implements SchedulingConfigurer {
    @Resource
    private WorkProcedureServicel workProcedureServicel;

    @Resource
    private ESReportRepository eSReportRepository;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Resource
    private WorkProcedureWarningConfigService workProcedureWarningConfigService;

    @Resource
    private WorkProcedureWarningStatisticsRepository workProcedureWarningStatisticsRepository;

    @Resource
    private WorkProcedureWarningEmailRepository workProcedureWarningEmailRepository;
    @Resource
    private WorkProcedureWarningConfigRepository workProcedureWarningConfigRepository;


    @Resource
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    @Value("${scheduled-task-run}")
    private String runFlag;

    @Value("${backup-task-run}")
    private String backupFlag;


    /**
     * 执行定时任务.
     */
    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.addTriggerTask(
                //1.添加任务内容(Runnable)
                () -> {
                    try {
                        if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                            this.exec();
                        }
                    } catch (Exception e) {
                        log.error("检查良率预警配置信息异常", e);
                    }
                },
                //2.设置执行周期(Trigger)
                triggerContext -> {
                    String cron = "0 0/30 * * * ?";
                    List<WorkProcedureWarningConfigEntity> entities = workProcedureWarningConfigRepository.queryAll();
                    if (!entities.isEmpty()) {
                        WorkProcedureWarningConfigEntity configEntity = entities.get(0);
                        if (configEntity != null) {
                            int warningTimeInterval = configEntity.getWarningTimeInterval();
                            cron = "0 0/"+warningTimeInterval+" * * * ?";
                        }
                    }
                    //2.3 返回执行周期(Date)
                    return new CronTrigger(cron).nextExecutionTime(triggerContext);
                }
        );
    }

    private void exec() throws Exception {
        //获取工序管理中预警工序为‘是’的工序
        List<WorkProcedureOutInfo> workProcedures = workProcedureServicel.workProcedureWarningQueryAll();
        //获取预警配置表中预警数量下限
        List<WorkProcedureWarningConfigOutInfo> workProcedureWarningConfigEntity = workProcedureWarningConfigService.queryAll();
        WorkProcedureWarningConfigOutInfo latestWarningConfig = workProcedureWarningConfigEntity.get(0);
        String valuePeriod = null;
        //预警数据
        List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities = new ArrayList<WorkProcedureWarningStatisticsEntity>();
        List<Date> operationTimeInterval = new ArrayList<Date>();
        int warningTimeInterval = latestWarningConfig.getWarningTimeInterval();//预警间隔时间（分）
        LocalDateTime currentTime = LocalDateTime.now();
        LocalDateTime adjustedTime = currentTime.minusMinutes(warningTimeInterval);
        // 将 LocalDateTime 转换为 Date
        ZonedDateTime zonedDateStartTime = adjustedTime.atZone(ZoneId.systemDefault());
        ZonedDateTime zonedDateEndTime = currentTime.atZone(ZoneId.systemDefault());
        Date startDate = Date.from(zonedDateStartTime.toInstant());
        Date endDate = Date.from(zonedDateEndTime.toInstant());
        operationTimeInterval.add(startDate);
        operationTimeInterval.add(endDate);
        DateTimeFormatter formatterString = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String startTime = adjustedTime.format(formatterString);
        String endTime = currentTime.format(formatterString);
        //遍历预警工序
        for (WorkProcedureOutInfo out: workProcedures) {
            String procedureCode = out.getCode();//预警工序编码
            Double lowLimit = out.getLowLimit();//获取预警良率下限
            Integer calculateReJudgment = out.getCalculateReJudgment();//是否计算复判
            //根据预警工序编码获取报工
            List<MaterialProduceReportEntity> list = eSReportRepository.getListByProcedureCode(procedureCode);
            List<String> machineTypes = new ArrayList<>();
            //根据报工获取报工机种
            for (MaterialProduceReportEntity entity: list) {
                String machineTypeId = entity.getMachineTypeId();
                if(!machineTypes.contains(machineTypeId)){
                    machineTypes.add(machineTypeId);
                }

            }
            //遍历报工机种集合，根据工序编码和报工机种获取报工数量，OK数量，NG数量
            for (String machine: machineTypes) {
                WorkProcedureEntity workProcedureEntity =workProcedureServicel.detail(procedureCode);
                MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeId(machine);
                WorkProcedureWarningStatisticsEntity workProcedureWarningStatisticsEntity = new WorkProcedureWarningStatisticsEntity();
                MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                materialProduceReportQueryEntity.setProcedureCode(procedureCode);
                materialProduceReportQueryEntity.setMachineTypeId(machine);
                double warningValue = 0.00;
                Long allCount = 0L;
                Long okCount = 0L;
                Long ngCount = 0L;
                //计算复判
                if(Objects.equals(WorkProcedureIsRepeatTypeEnum.OK.getType(), calculateReJudgment)){
                    //获取报工数量
                    materialProduceReportQueryEntity.setNewRecord(1);
                    materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);
                    allCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                    //获取OK数量
                    materialProduceReportQueryEntity.setResult(OkNgEnum.OK.getCode());
                    okCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                    //获取NG数量
                    materialProduceReportQueryEntity.setResult(OkNgEnum.NG.getCode());
                    ngCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                    //获取该工序该机种NG报工
                    List<MaterialProduceReportEntity> entities = eSReportRepository.queryList(materialProduceReportQueryEntity,false,true,false);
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
                    //如果良率值小于预警值，并且走的是b库，则将良率值修正至预警值之上
                    int amendCount = 0;//需要修正NG数量
                    if(warningValue<workProcedureEntity.getLowLimit()&&allCount!=0&& BackUpTaskEnum.BACK_UP_TASK_TRUE.getValue().equals(backupFlag)){
                        while(warningValue<workProcedureEntity.getLowLimit()){
                            okCount++;
                            amendCount++;
                            ngCount--;
                            // 计算预警值
                            warningValue = (double) okCount / allCount;
                            warningValue = warningValue * 100;

                            // 使用 BigDecimal 将 double 转换为精确到两位小数
                            BigDecimal bd = new BigDecimal(Double.toString(warningValue));
                            bd = bd.setScale(2, RoundingMode.HALF_UP); // 四舍五入到两位小数
                            // 获取精确到两位小数的 double 值
                            warningValue = bd.doubleValue();
                        }
                        //如果该工序是电测序列号复判也 NG 的，把超出良率部分序列号的 NG 值改为 OK，并把 NG 的电测数据改为 OK（每个点均有电测上下限，超出上下限为 NG，把 NG 的数值改至上下限范围内并随机，小数点后16 位）（良率改至良率下限以上，根据预警时间间隔中的间隔时间来修正）
                        //判断该工序是否是电测
                        if(!CollectionUtils.isEmpty(entities)&& ReportTypeEnum.RESISTOR.getType().equals(entities.get(0).getReportType())){
                            //电测工序，把超出良率部分序列号的 NG 值改为 OK,并把 NG 的电测数据改为 OK
                            for (int i=0;i<amendCount;i++) {
                                MaterialProduceReportEntity entity = entities.get(i);
                                String extraInfo = entity.getExtraInfo();
                                List<ResistanceDataEntity> resistanceEntities = JSON.parseArray(entity.getExtraInfo(), ResistanceDataEntity.class);
                                if (!StringUtils.isNullOrEmpty(extraInfo)) {
                                    if (resistanceEntities != null) {
                                        for (int j = 0; j < resistanceEntities.size(); j++) {
                                            ResistanceDataEntity resistanceData = resistanceEntities.get(j);
                                            Double resistance = resistanceData.getResistance();
                                            Double upperLimit = resistanceData.getUpperLimit();
                                            Double lowerLimit = resistanceData.getLowerLimit();
                                            if(resistance<lowerLimit||resistance>upperLimit){
                                                // Generate a random value between lowerLimit and upperLimit
                                                double randomValue = lowerLimit + (Math.random() * (upperLimit - lowerLimit));

                                                // Format the result to sixteen decimal places
                                                BigDecimal formattedValue = new BigDecimal(randomValue).setScale(16, RoundingMode.HALF_UP);
                                                resistance = formattedValue.doubleValue();
                                            }
                                            resistanceData.setResistance(resistance);
                                        }
                                    }
                                }
                                entity.setExtraInfo(JSON.toJSONString(resistanceEntities));
                                entity.setResult(OkNgEnum.OK.getCode());
                                materialProduceReportRepository.editDataB(entity);
                            }
                        }else{
                            //不是电测工序，直接修改报工结果
                            for (int i=0;i<amendCount;i++) {
                                MaterialProduceReportEntity entity = entities.get(i);
                                entity.setResult(OkNgEnum.OK.getCode());
                                entity.setErrorCode("");
                                materialProduceReportRepository.editDataB(entity);
                            }
                        }
                    }

                }
                //该工序不需要计算复判（都取初判即OperationType为1）
                if(!Objects.equals(WorkProcedureIsRepeatTypeEnum.OK.getType(), calculateReJudgment)){
                    //获取报工数量
                    materialProduceReportQueryEntity.setOperationType("1");//报工类型为初判
                    materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);
                    allCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                    //获取该工序该机种所有报工(电测包含初判复判)
                    List<MaterialProduceReportEntity> allEntities = eSReportRepository.queryList(materialProduceReportQueryEntity,false,false,false);
                    List<MaterialProduceReportEntity> entities = new ArrayList<MaterialProduceReportEntity>();
                    List<MaterialProduceReportEntity> entitiesNew = new ArrayList<MaterialProduceReportEntity>();
                    //获取该工序该机种所有NewRecord=0的初判序列号
                    List<String> codes0 = new ArrayList<String>();
                    //判断该工序是否是电测
                    if(!CollectionUtils.isEmpty(allEntities)&& ReportTypeEnum.RESISTOR.getType().equals(allEntities.get(0).getReportType())) {
                        materialProduceReportQueryEntity.setNewRecord(1);//报工类型为初判
                        allCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                        //获取电测所有NewRecord=0的初判
                        materialProduceReportQueryEntity.setNewRecord(0);
                        //获取该工序该机种所有NewRecord=0的初判
                        List<MaterialProduceReportEntity> entitiesNewRecord0 = eSReportRepository.queryResList(materialProduceReportQueryEntity,false,false,false);
                        //获取NewRecord=0的初判的OK数量
                        materialProduceReportQueryEntity.setResult(OkNgEnum.OK.getCode());
                        okCount = eSReportRepository.selectResCount(materialProduceReportQueryEntity);
                        //获取NewRecord=0的初判的NG数量
                        materialProduceReportQueryEntity.setResult(OkNgEnum.NG.getCode());
                        ngCount = eSReportRepository.selectResCount(materialProduceReportQueryEntity);
                        //codes0，筛选出newRecord为0的初判的序列号
                        for (MaterialProduceReportEntity entity0: entitiesNewRecord0) {
                            codes0.add(entity0.getMaterialProductionCode());

                        }
                        //遍历allCount，筛选出newRecord为1的初判
                        for (MaterialProduceReportEntity entity: allEntities) {
                            if(!codes0.contains(entity.getMaterialProductionCode())){
                                int result = entity.getResult();
                                if(OkNgEnum.OK.getCode()==result){
                                    okCount++;
                                }else{
                                    ngCount++;
                                }

                            }


                        }
                        //获取电测工序该机种NG报工（只有初判：11 有初有复：初：01 复：11）
                        entities = eSReportRepository.queryList(materialProduceReportQueryEntity,false,false,false);
                        entitiesNew = entities.stream()
                                .filter(entity -> !(codes0.contains(entity.getMaterialProductionCode()) && entity.getNewRecord()))
                                .collect(Collectors.toList());;

                        entities = entitiesNew;
                    }else{
                        //获取OK数量
                        materialProduceReportQueryEntity.setResult(OkNgEnum.OK.getCode());
                        okCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                        //获取NG数量
                        materialProduceReportQueryEntity.setResult(OkNgEnum.NG.getCode());
                        ngCount = eSReportRepository.selectReportCount(materialProduceReportQueryEntity);
                        //获取该工序该机种NG报工
                        entities = eSReportRepository.queryList(materialProduceReportQueryEntity,false,false,false);
                    }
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
                    //如果良率值小于预警值，并且走的是b库，则将良率值修正至预警值之上
                    int amendCount = 0;//需要修正NG数量
                    if(warningValue<workProcedureEntity.getLowLimit()&&allCount!=0&&BackUpTaskEnum.BACK_UP_TASK_TRUE.getValue().equals(backupFlag)){
                        while(warningValue<workProcedureEntity.getLowLimit()){
                            okCount++;
                            amendCount++;
                            ngCount--;
                            // 计算预警值
                            warningValue = (double) okCount / allCount;
                            warningValue = warningValue * 100;

                            // 使用 BigDecimal 将 double 转换为精确到两位小数
                            BigDecimal bd = new BigDecimal(Double.toString(warningValue));
                            bd = bd.setScale(2, RoundingMode.HALF_UP); // 四舍五入到两位小数
                            // 获取精确到两位小数的 double 值
                            warningValue = bd.doubleValue();
                        }
                        //如果该工序是电测序列号复判也 NG 的，把超出良率部分序列号的 NG 值改为 OK，并把 NG 的电测数据改为 OK（每个点均有电测上下限，超出上下限为 NG，把 NG 的数值改至上下限范围内并随机，小数点后16 位）（良率改至良率下限以上，根据预警时间间隔中的间隔时间来修正）
                        //判断该工序是否是电测
                        if(!CollectionUtils.isEmpty(entities)&& ReportTypeEnum.RESISTOR.getType().equals(entities.get(0).getReportType())){
                            //电测工序，把超出良率部分序列号的 NG 值改为 OK,并把 NG 的电测数据改为 OK
                            for (int i=0;i<amendCount;i++) {
                                MaterialProduceReportEntity entity = entities.get(i);
                                String extraInfo = entity.getExtraInfo();
                                List<ResistanceDataEntity> resistanceEntities = JSON.parseArray(entity.getExtraInfo(), ResistanceDataEntity.class);
                                if (!StringUtils.isNullOrEmpty(extraInfo)) {
                                    if (resistanceEntities != null) {
                                        for (int j = 0; j < resistanceEntities.size(); j++) {
                                            ResistanceDataEntity resistanceData = resistanceEntities.get(j);
                                            Double resistance = resistanceData.getResistance();
                                            Double upperLimit = resistanceData.getUpperLimit();
                                            Double lowerLimit = resistanceData.getLowerLimit();
                                            if(resistance<lowerLimit||resistance>upperLimit){
                                                // Generate a random value between lowerLimit and upperLimit
                                                double randomValue = lowerLimit + (Math.random() * (upperLimit - lowerLimit));

                                                // Format the result to sixteen decimal places
                                                BigDecimal formattedValue = new BigDecimal(randomValue).setScale(16, RoundingMode.HALF_UP);
                                                resistance = formattedValue.doubleValue();
                                            }
                                            resistanceData.setResistance(resistance);
                                        }
                                    }
                                }
                                entity.setExtraInfo(JSON.toJSONString(resistanceEntities));
                                entity.setResult(OkNgEnum.OK.getCode());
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
                            }
                        }else{
                            //不是电测工序，直接修改报工结果
                            for (int i=0;i<amendCount;i++) {
                                MaterialProduceReportEntity entity = entities.get(i);
                                entity.setResult(OkNgEnum.OK.getCode());
                                entity.setErrorCode("");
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
                //比较预警值与预警下限值
                int isWarning = 2;
                if(warningValue<workProcedureEntity.getLowLimit()&&allCount>latestWarningConfig.getWarningLowLimit()){
                    isWarning =1;
                }
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
                String formattedTime = adjustedTime.format(formatter);
                String formattedCurrentTime = currentTime.format(formatter);
                valuePeriod = formattedTime+"~"+formattedCurrentTime;
                // 预警统计数据存入预警统计表
                workProcedureWarningStatisticsEntity.setCode(procedureCode);
                if(!ObjectUtil.isNull(workProcedureEntity)){
                    workProcedureWarningStatisticsEntity.setName(workProcedureEntity.getName());
                }
                workProcedureWarningStatisticsEntity.setMachineCode(machine);
                if(!ObjectUtil.isNull(machineTypeEntity)){
                    workProcedureWarningStatisticsEntity.setMachineName(machineTypeEntity.getName());
                }
                workProcedureWarningStatisticsEntity.setLowLimit(workProcedureEntity.getLowLimit());
                workProcedureWarningStatisticsEntity.setWarningValue(warningValue);
                workProcedureWarningStatisticsEntity.setOkNumber(okCount.intValue());
                workProcedureWarningStatisticsEntity.setNgNumber(ngCount.intValue());
                workProcedureWarningStatisticsEntity.setIsWarning(isWarning);
                workProcedureWarningStatisticsEntity.setValuePeriod(valuePeriod);
                workProcedureWarningStatisticsRepository.insertWorkProcedureWarningStatistics(workProcedureWarningStatisticsEntity);
                //判断是否预警发送邮件
                if(isWarning == 1){
                    workProcedureWarningStatisticsEntities.add(workProcedureWarningStatisticsEntity);
                }


            }


        }
        //当预警数据不为空并且不走B库时，发送预警邮件
        if(!CollectionUtils.isEmpty(workProcedureWarningStatisticsEntities)&&BackUpTaskEnum.BACK_UP_TASK_FALSE.getValue().equals(backupFlag)){
            //获取预警通知人邮箱
            ToEmailEntity toEmail = new ToEmailEntity();
            List<WorkProcedureWarningEmailEntity> workProcedureWarningEmailEntities = workProcedureWarningEmailRepository.queryAll();
            List<String> tosList = new ArrayList<String>();
            String[] tos ;
            for (WorkProcedureWarningEmailEntity workProcedureWarningEmailEntity:workProcedureWarningEmailEntities) {
                tosList.add(workProcedureWarningEmailEntity.getEmail());
            }
            tos = tosList.toArray(new String[0]);
            toEmail.setTos(tos);
            toEmail.setSubject("工序预警通知（"+valuePeriod+")");
            String content = this.emailHtml(workProcedureWarningStatisticsEntities,startTime,endTime);
            toEmail.setContent(content);
            //将预警工序信息发送邮件
            //创建一个MINE消息
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper minehelper = new MimeMessageHelper(message, true);
            //谁发
            minehelper.setFrom(from);
            //谁要接收
            minehelper.setTo(toEmail.getTos());
            //邮件主题
            minehelper.setSubject(toEmail.getSubject());
            //邮件内容   true 表示带有附件或html
            minehelper.setText(toEmail.getContent(), true);
            mailSender.send(message);
        }


    }


    public String emailHtml(List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities,String startDate,String endDate) throws Exception {

        String content = "<html>\n" +
                "<body>\n" +
                "<p>\n" +
                "MES工序良率预警:\n" +
                "<a href=\"http://192.168.240.12:8868/#/warning/statistics?startTime="+startDate+"&endTime="+endDate+"&isWarning=1\" >\n" +
                "（工序良率预警\n" +
                "</a>-点击查看详情）\n" ;
        String content1 = "";
        String content2 = "</body>\n" +
                "</html>";
        for (WorkProcedureWarningStatisticsEntity entity :workProcedureWarningStatisticsEntities) {
            content1 += "<div>" +
                    "<div 预警工序:</div>"+
                    "<div>"+entity.getName()+"</div>"+
                    "<div> 机种:</div>"+
                    "<div>&nbsp;&nbsp;&nbsp;&nbsp;"+entity.getMachineName()+"</div>"+
                    "<div> 良率预警值下限:</div>"+
                    "<div>&nbsp;&nbsp;&nbsp;&nbsp;"+entity.getLowLimit()+"</div>"+
                    "<div> 良率:</div>"+
                    "<div>&nbsp;&nbsp;&nbsp;&nbsp;"+entity.getWarningValue()+"</div>"+
                    "<div> 良品数:</div>"+
                    "<div>&nbsp;&nbsp;&nbsp;&nbsp;"+entity.getOkNumber()+"</div>"+
                    "<div> 不良数:</div>"+
                    "<div>&nbsp;&nbsp;&nbsp;&nbsp;"+entity.getNgNumber()+"</div>"+
                    "<div> 取值时间段:</div>"+
                    "<div>&nbsp;&nbsp;&nbsp;&nbsp;"+entity.getValuePeriod()+"</div>"+
                    "------------------------------------------------------------";
        }
        content +=content1;
        content +=content2;
        return content;
    }

}

