package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.WorkProcedureServicel;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.enums.OkNgEnum;
import cn.com.pinai.user.enums.WorkProcedureIsRepeatTypeEnum;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 冶具预警定时任务(统计前一天的数据)
 */
@Component
@Slf4j
public class WorkProcedureWarningStatisticsEmailJobHandler {

    @Resource
    private WorkProcedureWarningEmailRepository workProcedureWarningEmailRepository;

    @Resource
    private WorkProcedureWarningDayStatisticsRepository workProcedureWarningDayStatisticsRepository;


    @Resource
    private JavaMailSender mailSender;


    @Value("${spring.mail.username}")
    private String from;

    @Value("${scheduled-task-run}")
    private String runFlag;


    // 每天八点开始执行一次
    @Scheduled(cron = "0 0 8 * * ?")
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
        List<Date> dayCreateTimeInterval = new ArrayList<>();
        // 获取昨天的LocalDate
        LocalDate yesterday = LocalDate.now().minusDays(1);
        // 将LocalDate转换为Date类型（开始时间 00:00:00）
        Date startOfYesterday = Date.from(yesterday.atStartOfDay(ZoneId.systemDefault()).toInstant());
        // 获取昨天的结束时间（23:59:59.999999999）
        LocalDateTime endOfYesterdayLocalDateTime = yesterday.atTime(23, 59, 59, 999999999);
        Date endOfYesterday = Date.from(endOfYesterdayLocalDateTime.atZone(ZoneId.systemDefault()).toInstant());
        // 格式化时间
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        List<Date> createTimeInterval = new ArrayList<>();
        String time = formatter.format(startOfYesterday.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime())+"~"+formatter.format(endOfYesterday.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        WorkProcedureWarningDayStatisticsQueryEntity workProcedureWarningDayStatisticsQueryEntity = new WorkProcedureWarningDayStatisticsQueryEntity();
        dayCreateTimeInterval.add(startOfDayDate);
        dayCreateTimeInterval.add(endOfDayDate);
        workProcedureWarningDayStatisticsQueryEntity.setCreateTimeInterval(dayCreateTimeInterval);
        List<WorkProcedureWarningDayStatisticsEntity> list = workProcedureWarningDayStatisticsRepository.list(workProcedureWarningDayStatisticsQueryEntity);
        if(!CollectionUtils.isEmpty(list)){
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
            toEmail.setSubject("工序良率统计（"+time+")");
            String content = this.emailHtml(list,time);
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


    public String emailHtml(List<WorkProcedureWarningDayStatisticsEntity> workProcedureWarningDayStatisticsEntities,String time) {
        //获取工序中的机种名
        List<String> machines = new ArrayList<String>();
        for(WorkProcedureWarningDayStatisticsEntity entity:workProcedureWarningDayStatisticsEntities){
            if(!machines.contains(entity.getMachineName())){
                machines.add(entity.getMachineName());
            }
        }
        String content = "<html>\n" +
                "<body>\n" +
                "<h2>工序良率统计"+time+"<a href=\"#\">(工序良率统计-点击查看详情)</a></h2>" +
                "<table border=\"1px solid #ccc\" cellspacing=\"0\" cellpadding=\"0\">\n"+
                "<thead>\n"+
                "<tr>\n"+
                "<th rowspan=\"2\">机种</th>\n"+
                "<th rowspan=\"2\">工序</th>\n" +
                "<th rowspan=\"2\">预警次数</th>\n"+
                "<th rowspan=\"2\">良品数</th>\n"+
                "<th rowspan=\"2\">不良品数</th>\n"+
                "<th rowspan=\"2\">不良率 (%)</th>\n"+
                "<tr>\n"+
                "</thead>\n"+
                "<tbody>\n";
        String content1 = "";
        String content2 = "<tbody>\n"+
                "</table>\n"+
                "</body>\n" +
                "</html>";
        for(String machineName:machines){
            for (WorkProcedureWarningDayStatisticsEntity entity :workProcedureWarningDayStatisticsEntities) {
                if(machineName.equals(entity.getMachineName())) {
                    content1 += "<tr>\n" +
                            "<td>" + entity.getMachineName() + "</td>\n" +
                            "<td>" + entity.getName() + "</td>\n" +
                            "<td>" + entity.getWarningCount() + "</td>\n" +
                            "<td>" + entity.getOkNumber() + "</td>\n" +
                            "<td>" + entity.getNgNumber() + "</td>\n" +
                            "<td>" + String.format("%.2f", (entity.getWarningNgValue())) + "</td>\n" +
                            "</tr>\n";
                }
            }

        }
        content +=content1;
        content +=content2;
        return content;
    }

}
