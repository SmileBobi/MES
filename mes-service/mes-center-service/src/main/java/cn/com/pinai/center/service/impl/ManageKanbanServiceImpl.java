package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ManageKanbanResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ManageKanbanTimeTypeEnum;
import cn.com.pinai.center.enums.ManageKanbanTypeEnum;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.ManageKanbanRepository;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.center.service.AlarmService;
import cn.com.pinai.center.service.ManageKanbanService;
import cn.com.pinai.center.service.TargetYieldService;
import cn.com.pinai.center.utils.CalculateUtils;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.TimeIntervalHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产看板配置表 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-12-14 16:07:24
 */
@Service
@Slf4j
public class ManageKanbanServiceImpl implements ManageKanbanService {

    @Resource
    private ManageKanbanRepository manageKanbanRepository;

    @Resource
    private ESReportRepository esReportRepository;

    @Resource
    private AlarmService alarmService;

    @Resource
    private TargetYieldService targetYieldService;

    @Resource
    private ProductionErrorRepository productionErrorRepository;

    @Override
    public void add(ManageKanbanEntity manageKanbanEntity) {
        // TODO:校验重复、生成序列号
        ManageKanbanEntity entity = manageKanbanRepository.getManageKanbanEntityByUserId(TokenHelper.getUserId());
        Assert.isNull(entity, ManageKanbanResponseCode.MANAGE_KANBAN_EXISTED, TokenHelper.getUsername());

        manageKanbanRepository.add(manageKanbanEntity);
    }

    @Override
    public void edit(ManageKanbanEntity manageKanbanEntity) {
        manageKanbanRepository.edit(manageKanbanEntity, null);
    }

    @Override
    public PageResult<ManageKanbanEntity> pageQuery(ManageKanbanQueryEntity manageKanbanQueryEntity, PageQueryEntity
            pageQueryEntity) {
        return manageKanbanRepository.pageQuery(manageKanbanQueryEntity, pageQueryEntity);
    }

    @Override
    public Response modelOutputHandle(List<MachineTypeOutputEntity> machineTypes) {
        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setModelOutput(JSON.toJSONString(machineTypes));

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.MODEL_OUTPUT_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.MODEL_OUTPUT_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response productOutputHandle(List<ProductOutputEntity> materials) {
        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setProductOutput(JSON.toJSONString(materials));

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.PRODUCT_OUTPUT_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.PRODUCT_OUTPUT_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response modelOutputTrendHandle(List<MachineTypeOutputEntity> machineTypes) {
        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setModelOutputTrend(JSON.toJSONString(machineTypes));

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.MODEL_OUTPUT_TREND_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.MODEL_OUTPUT_TREND_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response equipmentDowntimeHandle(EquipmentDowntimeHandleEntity entity) {
        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setDowntimeMachineTypeId(entity.getMachineTypeId());
        manageKanbanEntity.setDowntimeEquipmentId(entity.getEquipmentId());

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.EQUIPMENT_DOWNTIME_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.EQUIPMENT_DOWNTIME_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response achievementRateHandle(String machineTypeId) {

        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setAchievementRateMachineTypeId(machineTypeId);

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.ACHIEVEMENT_RATE_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.ACHIEVEMENT_RATE_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response productAchievementRateTrendHandle(List<MachineTypeOutputEntity> machineTypes) {
        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setProductAchievementRateTrend(JSON.toJSONString(machineTypes));

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.ACHIEVEMENT_RATE_TREND_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.ACHIEVEMENT_RATE_TREND_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response poorHandle(String machineTypeId) {
        ManageKanbanEntity manageKanbanEntity = new ManageKanbanEntity();
        manageKanbanEntity.setPoorMachineTypeId(machineTypeId);

        if (!manageKanbanHandle(manageKanbanEntity, ManageKanbanTypeEnum.POOR_HANDLE)) {
            return Response.fail(ManageKanbanResponseCode.POOR_HANDLE_ERROR);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response manageKanbanQuery(ManageKanbanQueryEntity queryEntity) {
        ManageKanbanEntity entity = manageKanbanRepository.getManageKanbanEntityByUserId(TokenHelper.getUserId());

        if (ObjectUtil.isNull(entity)) {
            return Response.OK_VOID;
        }

        //机种产量
        if (ManageKanbanTypeEnum.MODEL_OUTPUT_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getModelOutput())) {
                return Response.OK_VOID;
            }

            List<MachineTypeOutputEntity> entities = JSON.parseArray(entity.getModelOutput(), MachineTypeOutputEntity.class);
            if (entities == null || entities.size() <= 0) {
                return Response.OK_VOID;
            }
            List<Date> timeInterval = getTimeInterval(queryEntity);
            if (timeInterval == null) {
                return Response.OK_VOID;
            }

            List<ManageKanbanModelOutputInfo> outputInfos = Collections.synchronizedList(new ArrayList<>());
            entities.parallelStream().forEach(machineTypeOutputEntity -> {
                MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                materialProduceReportQueryEntity.setMachineTypeId(machineTypeOutputEntity.getMachineTypeId());
                materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
                materialProduceReportQueryEntity.setOperationTimeInterval(timeInterval);
                Long yield = esReportRepository.selectCount(materialProduceReportQueryEntity);

                ManageKanbanModelOutputInfo outputInfo = new ManageKanbanModelOutputInfo();
                outputInfo.setMachineTypeId(machineTypeOutputEntity.getMachineTypeId());
                outputInfo.setName(machineTypeOutputEntity.getName());
                outputInfo.setYield(yield);
                outputInfos.add(outputInfo);
            });
            if (outputInfos.size() > 0) {
                return Response.ok(outputInfos);
            }

            return Response.OK_VOID;
        }

        //产品产量
        if (ManageKanbanTypeEnum.PRODUCT_OUTPUT_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getProductOutput())) {
                return Response.OK_VOID;
            }


            List<ProductOutputEntity> productOutputEntitys = JSON.parseArray(entity.getProductOutput(), ProductOutputEntity.class);
            if (productOutputEntitys == null || productOutputEntitys.size() <= 0) {
                return Response.OK_VOID;
            }
            List<Date> timeInterval = getTimeInterval(queryEntity);
            if (timeInterval == null) {
                return Response.OK_VOID;
            }

            List<ManageKanbanProductOutputInfo> outputInfos = Collections.synchronizedList(new ArrayList<>());
            productOutputEntitys.parallelStream().forEach(productOutputEntity -> {
                MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                materialProduceReportQueryEntity.setMaterialCode(productOutputEntity.getCode());
                materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
                materialProduceReportQueryEntity.setOperationTimeInterval(timeInterval);
                Long yield = esReportRepository.selectCount(materialProduceReportQueryEntity);

                ManageKanbanProductOutputInfo outputInfo = new ManageKanbanProductOutputInfo();
                outputInfo.setCode(productOutputEntity.getCode());
                outputInfo.setName(productOutputEntity.getName());
                outputInfo.setYield(yield);
                outputInfos.add(outputInfo);
            });
            if (outputInfos.size() > 0) {
                return Response.ok(outputInfos);
            }

            return Response.OK_VOID;
        }

        //机种产量趋势
        if (ManageKanbanTypeEnum.MODEL_OUTPUT_TREND_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getModelOutputTrend())) {
                return Response.OK_VOID;
            }

            List<MachineTypeOutputEntity> machineTypeOutputEntities = JSON.parseArray(entity.getModelOutputTrend(), MachineTypeOutputEntity.class);
            if (machineTypeOutputEntities == null || machineTypeOutputEntities.size() <= 0) {
                return Response.OK_VOID;
            }

            List<ManageKanbanModelTrendOutputInfo> timeIntervalList = new ArrayList<>();
            //本周
            if (ManageKanbanTimeTypeEnum.WEEK.getType().equals(queryEntity.getTimeQueryType())) {
                timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getWeekTimeIntervalList(new Date(), ManageKanbanModelTrendOutputInfo.class);
            }

            //本月
            if (ManageKanbanTimeTypeEnum.MONTH.getType().equals(queryEntity.getTimeQueryType())) {
                timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getMonthTimeIntervalList(new Date(), ManageKanbanModelTrendOutputInfo.class);
            }

            //本年
            if (ManageKanbanTimeTypeEnum.YEAR.getType().equals(queryEntity.getTimeQueryType())) {
                timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getYearTimeIntervalList(new Date(), ManageKanbanModelTrendOutputInfo.class);
            }

            //日历
            if (ManageKanbanTimeTypeEnum.CALENDAR.getType().equals(queryEntity.getTimeQueryType())) {
                if (queryEntity.getTimeQueryType() != null && queryEntity.getTimeInterval().size() < 2) {
                    return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
                }
                timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getCalendarTimeIntervalList(queryEntity.getTimeInterval().get(0), queryEntity.getTimeInterval().get(1), ManageKanbanModelTrendOutputInfo.class);
                if (timeIntervalList == null) {
                    return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
                }
            }

            List<List<ManageKanbanModelTrendOutputInfo>> result = Lists.newArrayList();

            if (timeIntervalList != null) {
                for (int i = 0; i < machineTypeOutputEntities.size(); i++) {
                    List<ManageKanbanModelTrendOutputInfo> outputInfos = Lists.newArrayList();
                    String machineTypeId = machineTypeOutputEntities.get(i).getMachineTypeId();
                    String name = machineTypeOutputEntities.get(i).getName();


                    for(ManageKanbanModelTrendOutputInfo info :timeIntervalList){
                        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                        materialProduceReportQueryEntity.setMachineTypeId(machineTypeId);
                        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
                        List<Date> dateList = new ArrayList<>();
                        dateList.add(DateHelper.asDate(info.getStartTime()));
                        dateList.add(DateHelper.asDate(info.getEndTime()));
                        materialProduceReportQueryEntity.setOperationTimeInterval(dateList);
                        Long yield = esReportRepository.selectCount(materialProduceReportQueryEntity);

                        ManageKanbanModelTrendOutputInfo outputInfo = new ManageKanbanModelTrendOutputInfo();
                        outputInfo.setMachineTypeId(machineTypeId);
                        outputInfo.setName(name);
                        outputInfo.setYield(yield);
                        outputInfo.setStartTime(info.getStartTime());
                        outputInfo.setEndTime(info.getEndTime());
                        outputInfos.add(outputInfo);
                    }

                    result.add(outputInfos);
                }

                if (result.size() > 0) {
                    return Response.ok(result);
                }
            }

            return Response.OK_VOID;
        }

        //设备宕机次数
        if (ManageKanbanTypeEnum.EQUIPMENT_DOWNTIME_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getDowntimeEquipmentId())) {
                return Response.OK_VOID;
            }
        }

        //产品达成率
        if (ManageKanbanTypeEnum.ACHIEVEMENT_RATE_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getAchievementRateMachineTypeId())) {
                return Response.OK_VOID;
            }
        }

        //产品达成率趋势
        if (ManageKanbanTypeEnum.ACHIEVEMENT_RATE_TREND_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getProductAchievementRateTrend())) {
                return Response.OK_VOID;
            }
        }

        //机种不良
        if (ManageKanbanTypeEnum.POOR_HANDLE.getType().equals(queryEntity.getManageKanbanQueryType())) {
            if (StringUtils.isBlank(entity.getPoorMachineTypeId())) {
                return Response.OK_VOID;
            }
        }

        return Response.OK_VOID;
    }

    /**
     * 宕机数量统计接口
     * @param downTimeReq
     * @return
     */
    @Override
    public Response<Integer> downTimeQuery(DownTimeReq downTimeReq) {
        if (ManageKanbanTimeTypeEnum.CALENDAR.equals(downTimeReq.getTimeQueryType())) {
            if (downTimeReq.getStartTime()==null || downTimeReq.getEndTime()==null) {
                return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
            }
        }
        setDownTimeQueryTime(downTimeReq);
        return Response.ok(alarmService.downTimeQuery(downTimeReq));
    }

    /**
     * 机种产量达成率
     * @param downTimeReq
     * @return
     */
    @Override
    public Response<String> productionAttainmentRate(DownTimeReq downTimeReq) {
        if (ManageKanbanTimeTypeEnum.CALENDAR.equals(downTimeReq.getTimeQueryType())) {
            if (downTimeReq.getStartTime()==null || downTimeReq.getEndTime()==null) {
                return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
            }
        }
        if (StringUtils.isBlank(downTimeReq.getMachineTypeId())) {
            return Response.fail(ManageKanbanResponseCode.MACHINE_TYPE_ID_IS_NOT_NULL);
        }
        setDownTimeQueryTime(downTimeReq);
        //获取机种每日目标产量
        TargetYieldQueryEntity target = new TargetYieldQueryEntity();
        target.setMachineTypeId(downTimeReq.getMachineTypeId());
        TargetYieldEntity entity = targetYieldService.detail(target);
        if(entity==null){
            return Response.ok("0.00%");
        }else{
            //(实际产量/目标产量)*100
            Long yield = 0L;
            if(!ManageKanbanTimeTypeEnum.YEAR.getType().equals(downTimeReq.getTimeQueryType())){
                yield = esReportRepository.selectCountByMachIneTypeId(downTimeReq);
            }else{
                //按年统计数据量过大，改为按月多次查询
                List<DownTimeReq> list = DateUtil.splitByMonth();
                for(DownTimeReq req :list){
                    downTimeReq.setStartTime(req.getStartTime());
                    downTimeReq.setEndTime(req.getEndTime());
                    yield += esReportRepository.selectCountByMachIneTypeId(downTimeReq);
                }
            }

            //计算日期时间差
            long days = downTimeReq.getStartTime().toLocalDate().until(downTimeReq.getEndTime().toLocalDate(), ChronoUnit.DAYS);
            log.info("产量信息：{},日期时间差：{}",yield,days);
            Double bfb = CalculateUtils.div(yield,entity.getTargetYield()*days,2);
            return Response.ok(bfb.toString()+"%");
        }
    }

    /**
     *
     * 产量达成率趋势
     * @param downTimeReq
     * @return
     */
    @Override
    public Response<List<TrendOutput>> productionAttainmentRateTrend(DownTimeReq downTimeReq) {
        List<TrendOutput> result = Lists.newArrayList();
        ManageKanbanEntity entity = manageKanbanRepository.getManageKanbanEntityByUserId(TokenHelper.getUserId());
        if (ObjectUtil.isNull(entity)) {
            return Response.OK_VOID;
        }
        if (ManageKanbanTimeTypeEnum.CALENDAR.equals(downTimeReq.getTimeQueryType())) {
            if (downTimeReq.getStartTime()==null || downTimeReq.getEndTime()==null) {
                return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
            }
        }
        //拆分查询日期
        setDownTimeQueryTime(downTimeReq);
        //获取需要统计的机种信息
        List<MachineTypeOutputEntity> machineTypeOutputEntities = JSON.parseArray(entity.getProductAchievementRateTrend(), MachineTypeOutputEntity.class);
        if(CollectionUtils.isNotEmpty(machineTypeOutputEntities)){
         for(MachineTypeOutputEntity typeOutputEntity: machineTypeOutputEntities){
             downTimeReq.setMachineTypeId(typeOutputEntity.getMachineTypeId());
             TrendOutput output = new TrendOutput();
             output.setMachineTypeId(typeOutputEntity.getMachineTypeId());
             output.setName(typeOutputEntity.getName());
             List<Long> resultValues = Lists.newArrayList();
             List<String> dates = Lists.newArrayList();
             if(ManageKanbanTimeTypeEnum.YEAR.getType().equals(downTimeReq.getTimeQueryType())){
                 //按年统计
                 List<MaterialProduceReportEntity> listEntity = Lists.newArrayList();
                 //按月拆分开始结束日期
                 List<DownTimeReq> list = DateUtil.splitByMonthStatistics();
                 for(DownTimeReq req :list){
                     downTimeReq.setStartTime(req.getStartTime());
                     downTimeReq.setEndTime(req.getEndTime());
                     listEntity.addAll(esReportRepository.selectListByMachIneTypeId(downTimeReq));
                 }
                 if(CollectionUtils.isNotEmpty(listEntity)){
                     listEntity.sort(Comparator.comparing(MaterialProduceReportEntity::getOperationTime));
                     Map<String,Long> map =listEntity.stream().collect(Collectors.groupingBy(item-> cn.hutool.core.date.DateUtil.format(item.getOperationTime(),"yyyy-MM"),Collectors.counting()));
                     List<String> strigList = new ArrayList<>(map.keySet());
                     Collections.sort(strigList);
                     for(String s:strigList){
                         resultValues.add(map.get(s));
                         dates.add(s);
                     }
                 }
             }else{
                 List<MaterialProduceReportEntity> list = esReportRepository.selectListByMachIneTypeId(downTimeReq);
                 if(CollectionUtils.isNotEmpty(list)){
                     list.sort(Comparator.comparing(MaterialProduceReportEntity::getOperationTime));
                     Map<String,Long> map  =list.stream().collect(Collectors.groupingBy(item-> cn.hutool.core.date.DateUtil.format(item.getOperationTime(),"yyyy-MM-dd"),Collectors.counting()));
                     List<String> strigList = new ArrayList<>(map.keySet());
                     Collections.sort(strigList);
                     for(String s:strigList){
                         resultValues.add(map.get(s));
                         dates.add(s);
                     }
                 }
             }
             if(dates.size() <= 0){
                 List<ManageKanbanModelTrendOutputInfo> timeIntervalList = new ArrayList<>();
                 //本周
                 if (ManageKanbanTimeTypeEnum.WEEK.getType().equals(downTimeReq.getTimeQueryType())) {
                     timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getWeekTimeIntervalList(new Date(), ManageKanbanModelTrendOutputInfo.class);
                 }

                 //本月
                 if (ManageKanbanTimeTypeEnum.MONTH.getType().equals(downTimeReq.getTimeQueryType())) {
                     timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getMonthTimeIntervalList(new Date(), ManageKanbanModelTrendOutputInfo.class);
                 }

                 //本年
                 if (ManageKanbanTimeTypeEnum.YEAR.getType().equals(downTimeReq.getTimeQueryType())) {
                     timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getYearTimeIntervalList(new Date(), ManageKanbanModelTrendOutputInfo.class);
                 }

                 //日历
                 if (ManageKanbanTimeTypeEnum.CALENDAR.getType().equals(downTimeReq.getTimeQueryType())) {
                     timeIntervalList = new TimeIntervalHelper<ManageKanbanModelTrendOutputInfo>().getCalendarTimeIntervalList(DateHelper.asDate(downTimeReq.getStartTime()),DateHelper.asDate(downTimeReq.getEndTime()), ManageKanbanModelTrendOutputInfo.class);
                     if (timeIntervalList == null) {
                         return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
                     }
                 }

                 for (ManageKanbanModelTrendOutputInfo s:timeIntervalList) {
                     String integerByDateString = null;
                     if(ManageKanbanTimeTypeEnum.YEAR.getType().equals(downTimeReq.getTimeQueryType())){
                         integerByDateString = DateUtil.getMonthByDateString(cn.hutool.core.date.DateUtil.format(s.getStartTime(), "yyyy-MM-dd")).toString();
                     }else{
                         integerByDateString = cn.hutool.core.date.DateUtil.format(s.getStartTime(), "yyyy-MM-dd");
                     }
                     dates.add(integerByDateString);
                 }
             }

             if(resultValues.size() <= 0 && dates.size() > 0){
                 for (String i: dates) {
                     resultValues.add(0L);
                 }
             }
             output.setDate(dates);
             output.setValue(resultValues);
             result.add(output);
          }
        }
        return Response.ok(result);
    }

    /**
     * 不良统计
     * @param downTimeReq
     * @return
     */
    @Override
    public Response<List<BadOutput>> badStatistics(DownTimeReq downTimeReq) {
        List<BadOutput> result = Lists.newArrayList();
        if (ManageKanbanTimeTypeEnum.CALENDAR.equals(downTimeReq.getTimeQueryType())) {
            if (downTimeReq.getStartTime()==null || downTimeReq.getEndTime()==null) {
                return Response.fail(ManageKanbanResponseCode.CALENDAR_TIME_ERROR);
            }
        }
        setDownTimeQueryTime(downTimeReq);

        ProductionErrorCensusEntity productionErrorCensusEntity = new ProductionErrorCensusEntity();
        productionErrorCensusEntity.setMachineTypeId(downTimeReq.getMachineTypeId());
        productionErrorCensusEntity.setStartTime(downTimeReq.getStartTime());
        productionErrorCensusEntity.setEndTime(downTimeReq.getEndTime());
        List<ErrorCensusEntity> errorCensus = esReportRepository.getErrorCensus(productionErrorCensusEntity);
        //按报工类型分组
        if (CollectionUtils.isNotEmpty(errorCensus)) {
            for(ErrorCensusEntity m:errorCensus){
              BadOutput badOutput = new BadOutput();
              badOutput.setName(productionErrorRepository.getOne(m.getErrorCode()).getErrorReason());
              badOutput.setValue(m.getNum().toString());
              result.add(badOutput);
            }
        }
        return Response.ok(result);
    }

    /**
     * 根据查询条件设置查询起止时间
     * @param downTimeReq
     */
    private void setDownTimeQueryTime(DownTimeReq downTimeReq){
        if (ManageKanbanTimeTypeEnum.WEEK.getType().equals(downTimeReq.getTimeQueryType())) {
            //本周开始
            downTimeReq.setStartTime(DateUtil.getFirstDayOfWeek());
            downTimeReq.setEndTime(LocalDateTime.of(LocalDate.now(), LocalTime.of(8,0,0)));
        }else if (ManageKanbanTimeTypeEnum.MONTH.getType().equals(downTimeReq.getTimeQueryType())){
            //本月
            downTimeReq.setStartTime(DateUtil.getFirstDayOfMonth());
            downTimeReq.setEndTime(LocalDateTime.of(LocalDate.now(), LocalTime.of(8,0,0)));
        }else if(ManageKanbanTimeTypeEnum.YEAR.getType().equals(downTimeReq.getTimeQueryType())){
            //本年
            downTimeReq.setStartTime(DateUtil.getFirstDayOfYear());
            downTimeReq.setEndTime(LocalDateTime.of(LocalDate.now(), LocalTime.of(8,0,0)));
        }else if(ManageKanbanTimeTypeEnum.YESTERDAY.getType().equals(downTimeReq.getTimeQueryType())){
            //昨日
            downTimeReq.setStartTime(DateUtil.getYesterday());
            downTimeReq.setEndTime(LocalDateTime.of(LocalDate.now(), LocalTime.of(8,0,0)));
        }
    }



    /**
     * 管理看板处理
     *
     * @param manageKanbanEntity
     * @return
     */
    public boolean manageKanbanHandle(ManageKanbanEntity manageKanbanEntity, ManageKanbanTypeEnum manageKanbanTypeEnum) {
        ManageKanbanEntity entity = manageKanbanRepository.getManageKanbanEntityByUserId(TokenHelper.getUserId());
        if (ObjectUtil.isNull(entity)) {
            return manageKanbanRepository.add(manageKanbanEntity);
        } else {
            manageKanbanEntity.setCreateUser(TokenHelper.getUserId());
            return manageKanbanRepository.edit(manageKanbanEntity, manageKanbanTypeEnum);
        }
    }

    public List<Date> getTimeInterval(ManageKanbanQueryEntity queryEntity) {
        //昨天
        if (ManageKanbanTimeTypeEnum.YESTERDAY.getType().equals(queryEntity.getTimeQueryType())) {
            return DateHelper.getYesterdayTimeInterval();
        }

        //本周
        if (ManageKanbanTimeTypeEnum.WEEK.getType().equals(queryEntity.getTimeQueryType())) {
            return DateHelper.getWeekTimeInterval();
        }

        //本月
        if (ManageKanbanTimeTypeEnum.MONTH.getType().equals(queryEntity.getTimeQueryType())) {
            return DateHelper.getMonthTimeInterval();
        }

        //本年
        if (ManageKanbanTimeTypeEnum.YEAR.getType().equals(queryEntity.getTimeQueryType())) {
            return DateHelper.getYearTimeInterval();
        }

        //日历
        if (ManageKanbanTimeTypeEnum.CALENDAR.getType().equals(queryEntity.getTimeQueryType())) {
            return queryEntity.getTimeInterval();
        }

        return null;
    }
}