package cn.com.pinai.center.job;

import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ScheduledTaskEnum;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.StationYieldWarningRepository;
import cn.com.pinai.center.utils.CalculateUtils;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 工站良率定时任务
 */
/*@Component*/
@Slf4j
public class RecordStationYieldJobHandler {

    @Resource
    private IdGenerator idGenerator;
    @Resource
    private ESReportRepository esReportRepository;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private StationYieldWarningRepository stationYieldWarningRepository;

    @Value("${scheduled-task-run}")
    private String runFlag;

    /**
     * 前两天的报工数据
     */
    private List<MaterialProduceReportEntity> materialProduceReporTwoDayList = new ArrayList<>();
    /**
     * 前一天的报工数据
     */
    private List<MaterialProduceReportEntity> materialProduceReporOneDayList = new ArrayList<>();

    // 每天的凌晨0点5分执行定时任务。
    @Scheduled(cron = "0 5 0 *  *  ? ")
    public void doHandler() {
        try {
            if (ScheduledTaskEnum.SCHEDULED_TASK_TRUE.getValue().equals(runFlag)) {
                this.exec();
            }
        } catch (Exception e) {
            log.error("记录工站良率异常", e);
        }
    }

    private void exec() {
        log.info("开始统计工站良率");
        // 获取前两天的所有报工数据------(数组A)
        materialProduceReporTwoDayList = getTwoDayReportDataList();
        if (CollectionUtil.isNotEmpty(materialProduceReporTwoDayList)) {
            // 获取前一天的报工数据
            materialProduceReporOneDayList = materialProduceReporTwoDayList.stream().filter((MaterialProduceReportEntity entity) ->
                    entity.getOperationTime().after(DateHelper.asDate(DateUtil.getYesterdayZeroHour())) && entity.getOperationTime().before(DateHelper.asDate(DateUtil.getTodayZeroHour()))).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(materialProduceReporOneDayList)) {
                // 按照报工工站分组
                Map<String, List<MaterialProduceReportEntity>> stationMap = materialProduceReporOneDayList.stream().collect(Collectors.groupingBy(MaterialProduceReportEntity::getReportType));
                // 循环每个工站
                stationMap.forEach((reportType, reportList) -> {
                    // 获取最新的一条数据------(数组C)
                    reportList = reportList.stream().filter((MaterialProduceReportEntity entity) -> entity.getNewRecord().equals(Boolean.TRUE)).collect(Collectors.toList());
                    // OK
                    List<MaterialProduceReportEntity> okList = reportList.stream().filter((MaterialProduceReportEntity entity) -> entity.getResult().equals(1)).collect(Collectors.toList());
                    // NG
                    List<MaterialProduceReportEntity> ngList = reportList.stream().filter((MaterialProduceReportEntity entity) -> entity.getResult().equals(0)).collect(Collectors.toList());
                    // 新增良率统计---统计昨天各个工站的良率
                    addStationYieldWarning(okList.size(), ngList.size(), reportType);
                    // 当前工站为电测、CCD报工时时,处理前两天的良率统计
                    if (ReportTypeEnum.RESISTOR.getType().equals(reportType) || ReportTypeEnum.CCD.getType().equals(reportType)) {
                        // 按电测/CCD报工的序列号查询全部电测/CCD报工（电测/CCD报工的序列号会有多次结果）------(数据B)
                        List<MaterialProduceReportEntity> resistorOrCcdAllData = new ArrayList<>();
                        // 从(数组C)取出所有的序列号
                        List<String> materialProductionCodes = reportList.stream().map(MaterialProduceReportEntity::getMaterialProductionCode).collect(Collectors.toList());
                        // 每次查询查1w条
                        List<List<String>> materialProductionCodeLists = splitList(materialProductionCodes, 10000);
                        if (CollectionUtil.isNotEmpty(materialProductionCodeLists)) {
                            materialProductionCodeLists.forEach((x) -> {
                                List<MaterialProduceReportEntity> resistorData = materialProduceReportRepository.getAllRecordByProductionCodeListAndReportType(x, reportType);
                                resistorOrCcdAllData.addAll(resistorData);
                            });
                        }
                        // 先判断前两天有没有统计数据
                        StationYieldWarningEntity yesterdayWarningEntity = stationYieldWarningRepository.getOneByDateAndReport(DateHelper.asDate(DateUtil.getBeforeYesterdayZeroHour()), reportType);
                        if (ObjectUtil.isNotNull(yesterdayWarningEntity)) {
                            // 查询当前最新序列号在(数据B)中的是否有小于当前序列号报工日期(按天)的数据-----(比昨天早一天的数据)
                            // 从(数据B)中筛选出比昨天早一天的数据（例如3号统计2号的良率，获取1号的数据---这个1号的数据说明当前最新序列号在数据B中是有小于当前序列号报工日期(按天)的数据）
                            List<MaterialProduceReportEntity> beforeYesterdayData = resistorOrCcdAllData.stream().filter((MaterialProduceReportEntity entity) ->
                                    entity.getOperationTime().after(DateHelper.asDate(DateUtil.getBeforeYesterdayZeroHour())) && entity.getOperationTime().before(DateHelper.asDate(DateUtil.getYesterdayZeroHour()))
                            ).collect(Collectors.toList());
                            // 需要处理的ok数量
                            List<String> okCountList = new ArrayList<>();
                            // 需要处理的ng数量
                            List<String> ngCountList = new ArrayList<>();
                            if (CollectionUtil.isNotEmpty(beforeYesterdayData)) {
                                List<MaterialProduceReportEntity> finalReportList = reportList;
                                // 如果有取出日期最早的那一条DC1
                                beforeYesterdayData.forEach((oldRecordEntity) -> {
                                    List<MaterialProduceReportEntity> newRecordEntity = finalReportList.stream().filter((MaterialProduceReportEntity reportEntity) -> reportEntity.getMaterialProductionCode().equals(oldRecordEntity.getMaterialProductionCode())).collect(Collectors.toList());
                                    if (newRecordEntity.size() == 1) {
                                        // 判断DC1测试结果和最新的测试结果是否一致(1---ok,0---ng)
                                        // 如果DC1为NG 最新为OK 需要更新DC1报工当天该工站的统计数据 不良数-1 重新计算
                                        // 如果DC1为OK 最新为NG 则良品数-1 重新计算
                                        // 如果DC1为NG 最新为NG 则不良数-1 重新计算
                                        // 如果DC1为OK 最新为OK 则良品数-1 重新计算
                                        if (oldRecordEntity.getResult().equals(1)) {
                                            okCountList.add(oldRecordEntity.getMaterialProductionCode());
                                        } else {
                                            ngCountList.add(oldRecordEntity.getMaterialProductionCode());
                                        }
                                    }
                                });
                                // 更新前两天的统计
                                updateBeforeYesterdayWarningEntity(yesterdayWarningEntity, ngCountList.size(), okCountList.size());
                            }
                        }
                    } else if (ReportTypeEnum.INSPECTION.getType().equals(reportType) || ReportTypeEnum.APPEARANCE.getType().equals(reportType)) {
                        // 判断当前该组序列号中没有初判数据时
                        List<MaterialProduceReportEntity> collect = reportList.stream().filter((MaterialProduceReportEntity materialProduceReportEntity) -> materialProduceReportEntity.getOperationType().equals(1)).collect(Collectors.toList());
                        if (collect.size() == 0) {
                            // 先判断昨天有没有统计数据
                            StationYieldWarningEntity yesterdayWarningEntity = stationYieldWarningRepository.getOneByDateAndReport(DateHelper.asDate(DateUtil.getBeforeYesterdayZeroHour()), reportType);
                            if (ObjectUtil.isNotNull(yesterdayWarningEntity)) {
                                // 需要处理的ok数量
                                List<String> okCountList = new ArrayList<>();
                                // 需要处理的ng数量
                                List<String> ngCountList = new ArrayList<>();
                                reportList.forEach((MaterialProduceReportEntity entity) -> {
                                    // 查询该序列号在数据A中的初判数据
                                    List<MaterialProduceReportEntity> newRecordEntity = materialProduceReporTwoDayList.stream().filter((MaterialProduceReportEntity reportEntity) -> reportEntity.getMaterialProductionCode().equals(entity.getMaterialProductionCode())).collect(Collectors.toList());
                                    if (newRecordEntity.size() == 1) {
                                        // 判断初判数据结果和本次最新的结果比对看是否一致(1---ok,0---ng)
                                        // 如果初判NG 复判OK 需要更新前一天该工站的统计数据 不良数-1 重新计算
                                        // 如果初判OK 复判NG 则前一天良品数-1 重新计算
                                        // 如果初判NG 复判NG 则前一天不良数-1 重新计算
                                        // 如果初判OK 复判OK 则前一天良品数-1 重新计算
                                        if (entity.getResult().equals(1)) {
                                            okCountList.add(entity.getMaterialProductionCode());
                                        } else {
                                            ngCountList.add(entity.getMaterialProductionCode());
                                        }
                                    }
                                });
                                // 更新前两天的统计
                                updateBeforeYesterdayWarningEntity(yesterdayWarningEntity, ngCountList.size(), okCountList.size());
                            }
                        }
                    }
                });
            }
        }
        log.info("结束统计工站良率");
    }

    /**
     * 更新前两天的统计
     *
     * @param yesterdayWarningEntity 昨天的良率统计
     * @param ngSize                 需要减去的不良数
     * @param okSize                 需要减去的良品数
     */
    private void updateBeforeYesterdayWarningEntity(StationYieldWarningEntity yesterdayWarningEntity, int ngSize, int okSize) {
        int currentOkCount = yesterdayWarningEntity.getCurrentOkCount() - okSize;
        int currentNgCount = yesterdayWarningEntity.getCurrentNgCount() - ngSize;
        yesterdayWarningEntity.setCurrentNgCount(currentNgCount);
        yesterdayWarningEntity.setCurrentOkCount(currentOkCount);
        yesterdayWarningEntity.setDefectRate(CalculateUtils.div(Long.valueOf(currentNgCount), Long.valueOf(currentOkCount + currentNgCount), 2));
        yesterdayWarningEntity.setUpdateTime(DateHelper.asDate(DateUtil.getTodayZeroHour()));
        stationYieldWarningRepository.edit(yesterdayWarningEntity);
        log.info("修改" + yesterdayWarningEntity.getStationName() + "良率：  不良数" + yesterdayWarningEntity.getCurrentNgCount() + "个，总数" + (currentOkCount + currentNgCount) + ",不良率" + yesterdayWarningEntity.getDefectRate());
    }

    /**
     * 新增良率统计
     *
     * @param okSize     OK数量
     * @param ngSize     NG数量
     * @param reportType 报工类型
     */
    private void addStationYieldWarning(int okSize, int ngSize, String reportType) {
        StationYieldWarningEntity stationYieldWarningEntity = new StationYieldWarningEntity();
        stationYieldWarningEntity.setReportType(reportType);
        stationYieldWarningEntity.setStationName(ReportTypeEnum.getEnumByType(reportType).getDesc());
        stationYieldWarningEntity.setStatisticsTime(DateHelper.asDate(DateUtil.getYesterdayZeroHour()));
        stationYieldWarningEntity.setUpdateTime(DateHelper.asDate(DateUtil.getYesterdayZeroHour()));
        stationYieldWarningEntity.setCurrentNgCount(ngSize);
        stationYieldWarningEntity.setCurrentOkCount(okSize);
        stationYieldWarningEntity.setDefectRate(CalculateUtils.div(Long.valueOf(ngSize), Long.valueOf(okSize + ngSize), 2));
        String warnId = idGenerator.generatorStationYieldWarningCode();
        stationYieldWarningEntity.setWarningId(warnId);
        stationYieldWarningRepository.add(stationYieldWarningEntity);
        log.info("新增" + ReportTypeEnum.getEnumByType(reportType).getDesc() + "良率：  不良数" + ngSize + "个，总数" + (okSize + ngSize) + ",不良率" + stationYieldWarningEntity.getDefectRate());
    }

    /**
     * 获取前两天的所有报工数据
     *
     * @return
     */
    private List<MaterialProduceReportEntity> getTwoDayReportDataList() {
        // 查询前两天的报工数据的总数
        List<Date> timeInterval = getTimeInterval();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setOperationTimeInterval(timeInterval);
        int count = esReportRepository.selectCount(materialProduceReportQueryEntity).intValue();
        log.info("统计工站良率【前两天报工数据的总数：总共" + count + "条】");
        int number = (int) Math.ceil((double) count / 50000);
        // 每次查询5w条
        int pageSize = 50000;
        for (int pageIndex = 0; pageIndex < number; pageIndex++) {
            List<MaterialProduceReportEntity> materialProduceReporList = esReportRepository.queryPageList(materialProduceReportQueryEntity, pageIndex, pageSize, Boolean.FALSE);
            materialProduceReporTwoDayList.addAll(materialProduceReporList);
        }
        log.info("统计工站良率【成功查询前两天的报工数据】");
        return materialProduceReporTwoDayList;
    }


    /**
     * 按指定大小，分隔集合，将集合按规定个数分为n个部分
     *
     * @param list
     * @param len
     * @return
     */
    public List<List<String>> splitList(List<String> list, int len) {

        if (list == null || list.isEmpty() || len < 1) {
            return Collections.emptyList();
        }

        List<List<String>> result = new ArrayList<>();

        int size = list.size();
        int count = (size + len - 1) / len;

        for (int i = 0; i < count; i++) {
            List<String> subList = list.subList(i * len, ((i + 1) * len > size ? size : len * (i + 1)));
            result.add(subList);
        }

        return result;
    }

    public List<Date> getTimeInterval() {
        List<Date> dateList = new ArrayList<>();
        Date today = DateHelper.asDate(DateUtil.getTodayZeroHour()); // 今天0点
        Date beforeTwo = DateHelper.asDate(DateUtil.getBeforeYesterdayZeroHour()); // 前两天0点
        dateList.add(beforeTwo);
        dateList.add(today);
        return dateList;
    }
}
