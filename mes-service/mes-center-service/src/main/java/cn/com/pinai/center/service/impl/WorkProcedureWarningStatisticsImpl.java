package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningConfigEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsQueryEntity;
import cn.com.pinai.center.constant.WorkProcedureIsWarningEnum;
import cn.com.pinai.center.converter.WorkProcedureWarningStatisticsConverter;
import cn.com.pinai.center.repository.WorkProcedureRepository;
import cn.com.pinai.center.repository.WorkProcedureWarningConfigRepository;
import cn.com.pinai.center.repository.WorkProcedureWarningStatisticsRepository;
import cn.com.pinai.center.service.WorkProcedureWarningStatisticsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.WorkProcedureWarningStatisticsHomePageOutInfo;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.TimeInterval;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * 预警统计信息管理impl
 *
 * @author junhe
 * @date 2024/05/27 9:36
 */
@Service
@Slf4j
public class WorkProcedureWarningStatisticsImpl implements WorkProcedureWarningStatisticsService {

    @Resource
    private WorkProcedureWarningStatisticsConverter workProcedureWarningStatisticsConverter;

    @Resource
    private WorkProcedureWarningStatisticsRepository workProcedureWarningStatisticsRepository;

    @Resource
    private WorkProcedureRepository workProcedureRepository;


    @Resource
    private WorkProcedureWarningConfigRepository workProcedureWarningConfigRepository;


    @Override
    public PageResult<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsQuery(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity
            pageQueryEntity) {
        PageResult<WorkProcedureWarningStatisticsEntity> pageResult = workProcedureWarningStatisticsRepository.workProcedureWarningStatisticsPageQuery(workProcedureWarningStatisticsQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<WorkProcedureWarningStatisticsEntity> queryList(WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity, PageQueryEntity
            pageQueryEntity) {
        List<WorkProcedureWarningStatisticsEntity> pageResult = workProcedureWarningStatisticsRepository.queryList(workProcedureWarningStatisticsQueryEntity, pageQueryEntity);
        for (WorkProcedureWarningStatisticsEntity entity:
        pageResult) {
            entity.setWarningFlag(WorkProcedureIsWarningEnum.getEnumByType(entity.getIsWarning()).getDesc());
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<WorkProcedureWarningStatisticsHomePageOutInfo> queryStatistics( ) {
        WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity = new WorkProcedureWarningStatisticsQueryEntity();
        List<WorkProcedureWarningStatisticsHomePageOutInfo> outlist = new ArrayList<WorkProcedureWarningStatisticsHomePageOutInfo>();
        //1.取基础资料中（工序管理）预警工序为是的工序
        //获取工序管理中预警工序为‘是’的工序
        List<WorkProcedureEntity> workProcedures = workProcedureRepository.workProcedureWarningQueryAll();
        // 获取当前日期
        LocalDate today = LocalDate.now();
        // 构建当天早上八点的时间
        LocalDateTime eightAM = today.atTime(LocalTime.of(8, 0));
        // 将 LocalDateTime 转换为 Date
        ZonedDateTime zonedDateTime = eightAM.atZone(ZoneId.systemDefault());
        Date dateStart = Date.from(zonedDateTime.toInstant());
        Date endStart = new Date();
        List<Date> createTimeInterval = new ArrayList<>();
        createTimeInterval.add(dateStart);
        createTimeInterval.add(endStart);
        int warningCounts = 0;
        //遍历预警工序，查询当日统计数据
        for (WorkProcedureEntity entity: workProcedures) {
            Date latestTime = null;
            warningCounts = 0;
            WorkProcedureWarningStatisticsHomePageOutInfo workProcedureWarningStatisticsHomePageOutInfo =new WorkProcedureWarningStatisticsHomePageOutInfo();
            workProcedureWarningStatisticsQueryEntity.setCode(entity.getCode());
            workProcedureWarningStatisticsQueryEntity.setIsWarning(1);
            workProcedureWarningStatisticsQueryEntity.setCreateTimeInterval(createTimeInterval);
            List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities= workProcedureWarningStatisticsRepository.list(workProcedureWarningStatisticsQueryEntity);
            if(!workProcedureWarningStatisticsEntities.isEmpty()){
                warningCounts = workProcedureWarningStatisticsEntities.size();
                latestTime = workProcedureWarningStatisticsEntities.get(0).getCreateTime();
            }

            workProcedureWarningStatisticsHomePageOutInfo.setCode(entity.getCode());
            workProcedureWarningStatisticsHomePageOutInfo.setName(entity.getName());
            workProcedureWarningStatisticsHomePageOutInfo.setWarningCounts(warningCounts);
            workProcedureWarningStatisticsHomePageOutInfo.setLatestTime(latestTime);
            if(warningCounts>0){
                outlist.add(workProcedureWarningStatisticsHomePageOutInfo);
            }
        }
        return outlist;
    }

    @Override
    public List<WorkProcedureWarningStatisticsHomePageOutInfo> queryStatisticsPicture(String dayFlag) {
        WorkProcedureWarningStatisticsQueryEntity workProcedureWarningStatisticsQueryEntity = new WorkProcedureWarningStatisticsQueryEntity();
        List<WorkProcedureWarningStatisticsHomePageOutInfo> outlist = new ArrayList<WorkProcedureWarningStatisticsHomePageOutInfo>();
        //1.取基础资料中（工序管理）预警工序为是的工序
        //获取工序管理中预警工序为‘是’的工序
        List<WorkProcedureEntity> workProcedures = workProcedureRepository.workProcedureWarningQueryAll();
        //获取配置表中配置的间隔时间
        List<WorkProcedureWarningConfigEntity> workProcedureWarningConfigEntity = workProcedureWarningConfigRepository.queryAll();
        int warningTimeInterval = 30;
        if(!CollectionUtil.isEmpty(workProcedureWarningConfigEntity)){
            warningTimeInterval = workProcedureWarningConfigEntity.get(0).getWarningTimeInterval();
        }
        // 获取当前时间
        LocalDateTime currentTime = LocalDateTime.now();
        // 将时间调整到整点
        LocalDateTime roundedTime = currentTime.truncatedTo(ChronoUnit.HOURS);
        List<TimeInterval> timeIntervals = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMdd");

        // 输出时间段
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH");

        LocalDateTime timeAgo = LocalDateTime.now();
        if("1".equals(dayFlag)){
            // 获取当前时间24小时之前的时间
            timeAgo = currentTime.minusHours(24);
        }else{
            // 获取30天之前的时间
            timeAgo = currentTime.minusDays(30);
        }

        int warningCounts = 0;
        //遍历预警工序，查询当日统计数据
        for (WorkProcedureEntity entity: workProcedures) {
            List<Integer> warningCountList = new ArrayList<>();
            List<String> valueTime = new ArrayList<>();
            Date latestTime = null;
            WorkProcedureWarningStatisticsHomePageOutInfo workProcedureWarningStatisticsHomePageOutInfo =new WorkProcedureWarningStatisticsHomePageOutInfo();
            workProcedureWarningStatisticsQueryEntity.setCode(entity.getCode());
            if("1".equals(dayFlag)){
                // 遍历从当前整点时间到过去24小时的时间段
                for (int i = 0; i < 24 * 60; i += warningTimeInterval) {
                    warningCounts = 0;
                    List<Date> createTimeInterval = new ArrayList<>();
                    LocalDateTime endTime = roundedTime.minusMinutes(i);
                    LocalDateTime startTime = endTime.minusMinutes(warningTimeInterval);
                    Date dateStart = toDate(startTime);
                    Date endStart = new Date();
                    createTimeInterval.add(dateStart);
                    createTimeInterval.add(endStart);
                    workProcedureWarningStatisticsQueryEntity.setCreateTimeInterval(createTimeInterval);
                    valueTime.add(dateFormat.format(dateStart));
                    //查询当前时间段预警次数
                    workProcedureWarningStatisticsQueryEntity.setIsWarning(1);
                    List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities= workProcedureWarningStatisticsRepository.list(workProcedureWarningStatisticsQueryEntity);
                    if(!CollectionUtil.isEmpty(workProcedureWarningStatisticsEntities)){
                        warningCounts = workProcedureWarningStatisticsEntities.size();
                        latestTime = workProcedureWarningStatisticsEntities.get(0).getCreateTime();
                    }
                    warningCountList.add(warningCounts);

                }
            }else if("2".equals(dayFlag)){
                // 获取当前时间并舍弃分钟和秒数，得到整点时间
                // 获取当前时间
                Calendar calendar = Calendar.getInstance();

                // 舍弃分钟和秒数
                calendar.set(Calendar.MINUTE, 0);
                calendar.set(Calendar.SECOND, 0);
                calendar.set(Calendar.MILLISECOND, 0);

                // 获取整点时间
                Date now = calendar.getTime();
                // 遍历过去30天
                for (int i = 0; i < 30; i++) {
                    warningCounts = 0;
                    List<Date> createTimeInterval = new ArrayList<>();
                    Date endTime = new Date(now.getTime() - i * 24 * 60 * 60 * 1000L);
                    Date startTime = new Date(endTime.getTime() - 24 * 60 * 60 * 1000L);
                    valueTime.add(sdf.format(startTime));
                    createTimeInterval.add(startTime);
                    createTimeInterval.add(endTime);
                    workProcedureWarningStatisticsQueryEntity.setCreateTimeInterval(createTimeInterval);
                    //查询当前时间段预警次数
                    workProcedureWarningStatisticsQueryEntity.setIsWarning(1);
                    List<WorkProcedureWarningStatisticsEntity> workProcedureWarningStatisticsEntities= workProcedureWarningStatisticsRepository.list(workProcedureWarningStatisticsQueryEntity);
                    if(!CollectionUtil.isEmpty(workProcedureWarningStatisticsEntities)){
                        warningCounts = workProcedureWarningStatisticsEntities.size();
                        latestTime = workProcedureWarningStatisticsEntities.get(0).getCreateTime();
                    }
                    warningCountList.add(warningCounts);
                }
            }
            //集合倒序
            Collections.reverse(valueTime);
            Collections.reverse(warningCountList);
            workProcedureWarningStatisticsHomePageOutInfo.setCode(entity.getCode());
            workProcedureWarningStatisticsHomePageOutInfo.setName(entity.getName());
            workProcedureWarningStatisticsHomePageOutInfo.setWarningCounts(warningCounts);
            workProcedureWarningStatisticsHomePageOutInfo.setLatestTime(latestTime);
            workProcedureWarningStatisticsHomePageOutInfo.setValueTime(valueTime);
            workProcedureWarningStatisticsHomePageOutInfo.setWarningCountList(warningCountList);
            outlist.add(workProcedureWarningStatisticsHomePageOutInfo);
        }
        return outlist;
    }

    // 将 LocalDateTime 转换为 Date
    public static Date toDate(LocalDateTime localDateTime) {
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        return Date.from(zonedDateTime.toInstant());
    }


}
