package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.GaugeMaintenanceConfirmReq;
import cn.com.pinai.center.bean.api.resp.GaugeUseOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.constant.MachineTypeResponseCode;
import cn.com.pinai.center.converter.WeldBeforeReportConverter;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.GaugeMaintenanceRecordService;
import cn.com.pinai.center.service.GaugeService;
import cn.com.pinai.center.service.GaugeUpkeepService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.*;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Service
@Slf4j
@BatchTypeAnnotation(BatchTypeEnum.GAUGE)
public class GaugeServiceImpl implements GaugeService, BatchHandler<GaugeEntity> {

    @Resource
    private GaugeRepository gaugeRepository;

    @Resource
    private GaugeUpkeepRepository gaugeUpkeepRepository;

    @Resource
    private GaugeMaintenanceRecordRepository gaugeMaintenanceRecordRepository;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    WorkProcedureRepository workProcedureRepository;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;


    @Resource
    private GaugeMaintenanceRecordService gaugeMaintenanceRecordService;

    @Resource
    private GaugeUpkeepService gaugeUpkeepService;

    @Resource
    private GaugeSheetRepository gaugeSheetRepository;

    @Resource
    private GaugeAcceptRepository acceptRepository;

    @Resource
    private GaugeEngineerRepository engineerRepository;

    @Resource
    private GaugeReviewRepository gaugeReviewRepository;

    @Resource
    private GaugeReportRecordRepository gaugeReportRecordRepository;

    @Resource
    private GaugeUpkeepWarningRepository gaugeUpkeepWarningRepository;

    @Resource
    private WeldBeforeReportRepository weldBeforeReportRepository;

    @Resource
    private WeldBeforeReportConverter weldBeforeReportConverter;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;


    @Override
    public boolean delete(String gaugeCode) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), GaugeResponseCode.GAUGE_STATUS_REVIEW_DELETE, gaugeCode);
        return gaugeRepository.del(gaugeCode);
    }

    @Override
    public synchronized void add(GaugeEntity gaugeEntity) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeEntity.getGaugeCode());
        Assert.isNull(entity, GaugeResponseCode.GAUGE_EXISTED, gaugeEntity.getGaugeCode());

        if (!StringUtils.isNullOrEmpty(gaugeEntity.getSheetCode())) {
            GaugeSheetEntity gaugeSheetEntity = gaugeSheetRepository.queryBySheetCode(gaugeEntity.getSheetCode());
            gaugeEntity.setGaugeSheetName(gaugeSheetEntity.getSheetName());
            gaugeEntity.setGaugeSheetAddress(gaugeSheetEntity.getSheetFileAddress());
        }
        if (gaugeEntity.getMaintainCycle() > 0) {
            Long maintainCycle = gaugeEntity.getMaintainCycle();
            gaugeEntity.setEstimateMaintainCount(maintainCycle);
            gaugeEntity.setLastMaintainCount(0L);
            gaugeEntity.setSurplusUseCount(maintainCycle);
        } else {
            gaugeEntity.setEstimateMaintainCount(0L);
            gaugeEntity.setLastMaintainCount(0L);
            gaugeEntity.setSurplusUseCount(0L);
        }
        if (!StringUtils.isNullOrEmpty(gaugeEntity.getMachineCode())) {
            MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeId(gaugeEntity.getMachineCode());
            Assert.notNull(machineTypeEntity, MachineTypeResponseCode.MACHINE_TYPE_IS_NULL, gaugeEntity.getMachineCode());
            gaugeEntity.setMachineName(machineTypeEntity.getName());
        }
        if (!StringUtils.isNullOrEmpty(gaugeEntity.getProcedureCode())) {
            WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(gaugeEntity.getProcedureCode());
            Assert.notNull(workProcedureEntity, BasicDataResponseCode.WORK_PROCEDURE_NOT_EXISTED);
            gaugeEntity.setProcedureName(workProcedureEntity.getName());
        }
        gaugeEntity.setUseCount(0L);
        gaugeRepository.add(gaugeEntity);
    }

    @Override
    public void edit(GaugeEntity gaugeEntity) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeEntity.getGaugeCode());
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeEntity.getGaugeCode());
        Assert.isFalse((gaugeEntity.getMaintainCycle() <= 0L), GaugeResponseCode.MAINTAIN_CYCLE_ERROR);
        if (!StringUtils.isNullOrEmpty(gaugeEntity.getSheetCode())) {
            GaugeSheetEntity gaugeSheetEntity = gaugeSheetRepository.queryBySheetCode(gaugeEntity.getSheetCode());
            gaugeEntity.setGaugeSheetName(gaugeSheetEntity.getSheetName());
            gaugeEntity.setGaugeSheetAddress(gaugeSheetEntity.getSheetFileAddress());
        }
        if (!StringUtils.isNullOrEmpty(gaugeEntity.getMachineCode())) {
            MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeId(gaugeEntity.getMachineCode());
            Assert.notNull(machineTypeEntity, MachineTypeResponseCode.MACHINE_TYPE_IS_NULL, gaugeEntity.getMachineCode());
            gaugeEntity.setMachineName(machineTypeEntity.getName());
        }
        if (!StringUtils.isNullOrEmpty(gaugeEntity.getProcedureCode())) {
            WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(gaugeEntity.getProcedureCode());
            Assert.notNull(workProcedureEntity, BasicDataResponseCode.WORK_PROCEDURE_NOT_EXISTED);
            gaugeEntity.setProcedureName(workProcedureEntity.getName());
        }
        if (gaugeEntity.getMaintainCycle() <= 0) {
            gaugeEntity.setEstimateMaintainCount(0L);
            gaugeEntity.setSurplusUseCount(0L);
        } else {
            if (!(gaugeEntity.getMaintainCycle().equals(entity.getMaintainCycle()))) {
                //未使用过
                if (entity.getUseCount() <= 0) {
                    gaugeEntity.setEstimateMaintainCount(gaugeEntity.getMaintainCycle());
                    gaugeEntity.setSurplusUseCount(gaugeEntity.getMaintainCycle());
                } else {
                    Long lastMaintainCount = 0L;
                    if (entity.getLastMaintainCount() != null) {
                        lastMaintainCount = entity.getLastMaintainCount();
                    }
                    Long maintainCycle = 0L;
                    if (gaugeEntity.getMaintainCycle() != null) {
                        maintainCycle = gaugeEntity.getMaintainCycle();
                    }
                    Long useCount = 0L;
                    if (entity.getUseCount() != null) {
                        useCount = entity.getUseCount();
                    }

                    gaugeEntity.setEstimateMaintainCount(lastMaintainCount + maintainCycle);
                    gaugeEntity.setLastMaintainCount(lastMaintainCount);

                    Long estimateMaintainCount = 0L;
                    if (gaugeEntity.getEstimateMaintainCount() != null) {
                        estimateMaintainCount = gaugeEntity.getEstimateMaintainCount();
                    }
                    Long surplusUseCount = estimateMaintainCount - useCount;
                    if (surplusUseCount >= 0) {
                        gaugeEntity.setSurplusUseCount(surplusUseCount);
                    } else {
                        gaugeEntity.setSurplusUseCount(0L);
                    }
                }
            } else {
                gaugeEntity.setLastMaintainCount(entity.getLastMaintainCount());
                gaugeEntity.setEstimateMaintainCount(entity.getEstimateMaintainCount());
                gaugeEntity.setSurplusUseCount(entity.getSurplusUseCount());
            }
        }

        gaugeRepository.edit(gaugeEntity);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public synchronized void addGaugeUpkeep(String gaugeCode) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        // 治具状态为正常、待保养时，才可以保养
        Assert.isFalse(!entity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus())
                && !entity.getGaugeStatus().equals(UpkeepEnum.TO_BE_MAINTAINED.getStatus()), GaugeResponseCode.GAUGE_UNDER_MAINTENANCE, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_NOT_REVIEWED, gaugeCode);
        //更新治具状态
        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.FAIL.getStatus());
        GaugeUpkeepEntity upkeepEntity = new GaugeUpkeepEntity();
        upkeepEntity.setGaugeCode(gaugeCode);
        upkeepEntity.setUseCount(entity.getUseCount());
        upkeepEntity.setStartTime(new Date());
        gaugeUpkeepRepository.add(upkeepEntity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public synchronized void endGaugeUpkeep(String gaugeCode) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        Assert.isFalse(entity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()), GaugeResponseCode.GAUGE_MAINTENANCE_SUCCESS, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_STOP_UPKEEP_NOT_REVIEWED, gaugeCode);
        //更新治具状态
        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SUCCEED.getStatus());
        //获取当前治具保养记录
        List<GaugeUpkeepEntity> gaugeUpkeepEntityList = gaugeUpkeepRepository.listByGaugeCode(gaugeCode);
        GaugeUpkeepEntity upkeepEntity = gaugeUpkeepEntityList.stream().findFirst().orElse(null);
        Assert.notNull(upkeepEntity, GaugeResponseCode.GAUGE_UPKEEP_NOT_EXISTED, gaugeCode);
        gaugeUpkeepRepository.endGaugeUpkeep(upkeepEntity.getId());

        //更新治具数据
        if (entity.getMaintainCycle() > 0) {
            entity.setEstimateMaintainCount(entity.getUseCount() + entity.getMaintainCycle());
            entity.setLastMaintainCount(entity.getUseCount());
            entity.setSurplusUseCount(entity.getMaintainCycle());
            gaugeRepository.edit(entity);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public synchronized void endGaugeUpkeepNew(String gaugeCode, List<Integer> upkeepItems) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        Assert.isFalse(entity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()), GaugeResponseCode.GAUGE_MAINTENANCE_SUCCESS, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_STOP_UPKEEP_NOT_REVIEWED, gaugeCode);
        //更新治具状态
        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SUCCEED.getStatus());
        //获取当前治具保养记录
        List<GaugeUpkeepEntity> gaugeUpkeepEntityList = gaugeUpkeepRepository.listByGaugeCode(gaugeCode);
        GaugeUpkeepEntity upkeepEntity = gaugeUpkeepEntityList.stream().findFirst().orElse(null);
        Assert.notNull(upkeepEntity, GaugeResponseCode.GAUGE_UPKEEP_NOT_EXISTED, gaugeCode);
        //根据治具编码去治具预警表中查询相关预警数据
        //查询预警中的记录
        GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity = new GaugeUpkeepWarningQueryEntity();
        gaugeUpkeepWarningQueryEntity.setStatus(UpkeepWarningEnum.FAIL.getStatus());
        gaugeUpkeepWarningQueryEntity.setGaugeCode(gaugeCode);
        List<GaugeUpkeepWarningEntity> GaugeUpkeepWarningEntities = gaugeUpkeepWarningRepository.list(gaugeUpkeepWarningQueryEntity);
        if(gaugeUpkeepService.endGaugeUpkeepNew(upkeepEntity, upkeepItems)){
            if(!CollectionUtils.isEmpty(GaugeUpkeepWarningEntities)){
                gaugeUpkeepWarningRepository.updateStatus(gaugeCode,UpkeepWarningEnum.SUCCEED.getStatus());
            }

        }

        //更新治具数据
        if (entity.getMaintainCycle() > 0) {
            entity.setEstimateMaintainCount(entity.getUseCount() + entity.getMaintainCycle());
            entity.setLastMaintainCount(entity.getUseCount());
            entity.setSurplusUseCount(entity.getMaintainCycle());
            gaugeRepository.edit(entity);
        }
    }


    @Override
    public PageResult<GaugeEntity> pageQuery(GaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(gaugeQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<GaugeEntity> pageResult = gaugeRepository.pageQuery(gaugeQueryEntity, pageQueryEntity);
        List<GaugeReportRecordEntity>  list = gaugeReportRecordRepository.getGaugeMaxDate();
        List<GaugeEntity> data = pageResult.getData();
        for (GaugeEntity entity : data) {
            String status = ReviewStatusEnum.getDescByStatus(entity.getStatus());
            String gaugeStatus = UpkeepEnum.getDescByStatus(entity.getGaugeStatus());
            String gaugeTypeDesc = GaugeTypeEnum.getDescByType(entity.getGaugeType());
            String categoryDesc = GaugeCategoryEnum.getDescByType(entity.getCategory());
            entity.setStatusDesc(status);
            entity.setGaugeStatusDesc(gaugeStatus);
            entity.setGaugeTypeDesc(gaugeTypeDesc);
            entity.setCategoryDesc(categoryDesc);
            if(CollectionUtil.isNotEmpty(list)){
                GaugeReportRecordEntity record = list.stream().filter(t -> t.getGaugeCode().equals(entity.getGaugeCode())).findFirst().orElse(null);
                if(record!=null){
                    entity.setLastUseDate(record.getCreateTime());
                }
            }
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<GaugeEntity> listQuery(GaugeQueryEntity gaugeQueryEntity) {
        if (StrUtil.isNotBlank(gaugeQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), gaugeQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                gaugeQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<GaugeEntity> data = gaugeRepository.list(gaugeQueryEntity);
        for (GaugeEntity entity : data) {
            String status = ReviewStatusEnum.getDescByStatus(entity.getStatus());
            String gaugeStatus = UpkeepEnum.getDescByStatus(entity.getGaugeStatus());
            String gaugeTypeDesc = GaugeTypeEnum.getDescByType(entity.getGaugeType());
            entity.setStatusDesc(status);
            entity.setGaugeStatusDesc(gaugeStatus);
            entity.setGaugeTypeDesc(gaugeTypeDesc);
        }
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public GaugeEntity checkEntityExist(String identifyingId) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        return entity;
    }

    @Override
    public List<GaugeEntity> listAvailableGauge() {
        GaugeQueryEntity entity = new GaugeQueryEntity();
        entity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        return gaugeRepository.list(entity);
    }

    @Override
    public List<GaugeEntity> listNoReportGauge(String category) {
        GaugeQueryEntity entity = new GaugeQueryEntity();
        entity.setGaugeType(GaugeTypeEnum.NO_REPORT.getType());
        entity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        entity.setGaugeStatus(UpkeepEnum.SUCCEED.getStatus());
        entity.setCategory(category);
        return gaugeRepository.list(entity);
    }

    @Override
    public void batchAgainstReviewHandler(GaugeEntity gaugeEntity, String identifyingId) {
        Assert.isFalse(gaugeEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        // 治具状态为正常时，才可以反审核
        Assert.isFalse(!gaugeEntity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()), BatchHandleResponseCode.STATUS_EQUAL_SUCCESS_CAN_AGAINST_REVIEW, identifyingId);
        Assert.isTrue(gaugeReviewRepository.backReview(gaugeEntity.getGaugeCode()), BatchHandleResponseCode.AGAINST_REVIEW_ERROR, gaugeEntity.getGaugeCode());
        Assert.isTrue(gaugeRepository.updateStatus(gaugeEntity.getGaugeCode(), ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ERROR, gaugeEntity.getGaugeCode());

    }

    @Override
    public void batchReviewHandler(GaugeEntity gaugeEntity, String identifyingId) {
        Assert.isFalse(gaugeEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(gaugeRepository.updateStatus(identifyingId, ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public List<GaugeEntity> getEntityByGaugeCodes(List<String> codeList) {
        return gaugeRepository.getEntityByGaugeCodes(codeList);
    }

    @Override
    public void increaseGaugeUseTimes(List<String> codeList, List<Integer> timesList) {
        gaugeRepository.increaseGaugeUseTimes(codeList, timesList);
    }

    @Override
    public Response<GaugeUseOutput> gaugeUseCheck(String gaugeCode) {
        GaugeCacheEntity entity = reportMsgCacheService.getGaugeCache(gaugeCode);
        GaugeUseOutput output = new GaugeUseOutput();
        output.setGaugeCode(gaugeCode);
        if (ObjectUtil.isNull(entity)) {
            GaugeEntity entityByGaugeCode = gaugeRepository.getEntityByGaugeCode(gaugeCode);
            Assert.isFalse(ObjectUtil.isNull(entityByGaugeCode), GaugeResponseCode.GAUGE_USE_INFO_NOT_EXISTED, gaugeCode);
            output.setUpperLimit(entityByGaugeCode.getSerialNumberUpperLimit());
            output.setUseCount(0);
            return Response.ok(output);
        }
        output.setUpperLimit(entity.getUpperLimit());
        output.setUseCount(entity.getProductionCodes().size());
        return Response.ok(output);
    }

    @Override
    public Response<GaugeEntity> getGaugeDetails(String gaugeCode) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        return Response.ok(entity);
    }

    @Override
    public void addGaugeMaintenance(String gaugeCode) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        // 治具状态为正常、待维修时，才可以进行维修！
        Assert.isFalse(!entity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus())
                && !entity.getGaugeStatus().equals(UpkeepEnum.TO_BE_REPAIRED.getStatus()), GaugeResponseCode.GAUGE_CAN_MAINTENANCE, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_NOT_REPAIRED, gaugeCode);
        //更新治具状态为维修中,更新治具开始维修时间
        gaugeRepository.updateMaintenanceStartTimeAndGaugeStatus(gaugeCode);
    }

    @Override
    public void addGaugeScrap(String gaugeCode) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        // 当治具状态为保养中、维修中时不可报废。
        Assert.isFalse(entity.getGaugeStatus().equals(UpkeepEnum.FAIL.getStatus())
                || entity.getGaugeStatus().equals(UpkeepEnum.IN_MAINTENANCE.getStatus()), GaugeResponseCode.GAUGE_CAN_NOT_SCRAP, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_NOT_SCRAP, gaugeCode);
        // 已报废不可重复报废
        Assert.isFalse(entity.getGaugeStatus().equals(UpkeepEnum.SCRAP.getStatus()), GaugeResponseCode.GAUGE_CAN_NOT_REPEAT_SCRAP, gaugeCode);
        // 更新治具状态为报废
        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SCRAP.getStatus());
    }


    @Override
    public void addGaugeContinuedUse(String gaugeCode, Long continueUseCount) {
        GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        // 只有报废状态可以续用
        Assert.isFalse(!entity.getGaugeStatus().equals(UpkeepEnum.SCRAP.getStatus()), GaugeResponseCode.GAUGE_IS_SCRAP_CAN_CONTINUED_USE, gaugeCode);
        // 续用时续用户提供续用使用次数，将该次数累加到治具寿命上限上
        gaugeRepository.addLifeUpperLimit(gaugeCode, continueUseCount);
        boolean flag = true;
        // 续用后需做验证：
        // 1、if 当前使用次数 >= 下次保养数      ; 治具状态 = 待保养
        // 2、if 最后一次维修记录的维修结果 == NG ; 治具状态 = 待维修
        if (entity.getUseCount() >= entity.getEstimateMaintainCount()) {
            // 更新治具状态为待保养
            gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.TO_BE_MAINTAINED.getStatus());
            flag = false;
        }
        // 查询维修记录
        List<GaugeMaintenanceRecordEntity> recordEntityList = gaugeMaintenanceRecordRepository.listByGaugeCode(gaugeCode);
        if (CollectionUtil.isNotEmpty(recordEntityList) && "0".equals(recordEntityList.get(0).getResult())) {
            // 更新治具状态为待维修
            gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.TO_BE_REPAIRED.getStatus());
            flag = false;
        }

        // 以上验证都不通过时，治具状态为正常
        if (flag) {
            // 更新治具状态为正常
            gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SUCCEED.getStatus());
        }
    }

    @Override
    public GaugeBatchHandleEntity batchHandleUseCount(GaugeBatchEntity batchEntity) {
        List<String> identifyingList = batchEntity.getIdentifyingList();
        GaugeBatchHandleEntity batchHandleEntity = new GaugeBatchHandleEntity(identifyingList.size());
        for (String gaugeCode : identifyingList) {
            GaugeHandleEntity entity = new GaugeHandleEntity(gaugeCode);
            try {
                GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
                Assert.notNull(gaugeEntity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
                Assert.isFalse(gaugeEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_NOT_USE_COUNT, gaugeCode);
                // 只有非报工治具且状态正常的治具才可以维护使用次数
                Assert.isFalse(!gaugeEntity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()) && !gaugeEntity.getGaugeType().equals(GaugeTypeEnum.NO_REPORT.getType()), BatchHandleResponseCode.GAUGE_USE_COUNT_MAINTENANCE_FAIL, gaugeCode);
                // 用户提供本次使用次数，将该次数累加到当前使用次数上
                gaugeRepository.addGaugeUseCount(gaugeEntity.getGaugeCode(), batchEntity.getUseCount());
                // 累加完成后需做验证：
                // 1、if 当前使用次数 >= 下次保养数   ;治具状态 = 待保养
                // 2、if 当前使用次数 >= 治具寿命上限 ;治具状态 = 报废
                if (gaugeEntity.getUseCount() + batchEntity.getUseCount() >= gaugeEntity.getEstimateMaintainCount()) {
                    // 更新治具状态为待保养
                    gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.TO_BE_MAINTAINED.getStatus());
                }
                if (gaugeEntity.getUseCount() + batchEntity.getUseCount() >= gaugeEntity.getLifeUpperLimit()) {
                    // 更新治具状态为报废
                    gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SCRAP.getStatus());
                }
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.ORDER_CLOSE_SUCCESS.getMessage(), gaugeCode));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
        return batchHandleEntity;
    }

    @Override
    public GaugeBatchHandleEntity batchHandleUseCountNew(GaugeBatchEntity batchEntity) {
        List<String> identifyingList = batchEntity.getIdentifyingList();
        GaugeBatchHandleEntity batchHandleEntity = new GaugeBatchHandleEntity(identifyingList.size());
        for (String gaugeCode : identifyingList) {
            GaugeHandleEntity entity = new GaugeHandleEntity(gaugeCode);
            try {
                GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
                Assert.notNull(gaugeEntity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
                Assert.isFalse(gaugeEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_NOT_USE_COUNT, gaugeCode);
                // 只有非报工治具且状态正常的治具才可以维护使用次数
                Assert.isFalse(!gaugeEntity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()) && !gaugeEntity.getGaugeType().equals(GaugeTypeEnum.NO_REPORT.getType()), BatchHandleResponseCode.GAUGE_USE_COUNT_MAINTENANCE_FAIL, gaugeCode);
                //获取穴数
                int cavity = gaugeEntity.getCavity();
                //计算使用过次数
                int useCount = ((((batchEntity.getUseCount() + identifyingList.size() - 1) / identifyingList.size()) + cavity) - 1) / cavity;
                // 用户提供本次使用次数，将该次数累加到当前使用次数上
                gaugeRepository.addGaugeUseCount(gaugeEntity.getGaugeCode(), useCount);
                // 更新预估剩余使用次数
                gaugeRepository.updateSurplusUseCount(gaugeEntity.getGaugeCode());
                // 累加完成后需做验证：
                // 1、if 当前使用次数 >= 下次保养数   ;治具状态 = 待保养
                // 2、if 当前使用次数 >= 治具寿命上限 ;治具状态 = 报废
                if (gaugeEntity.getUseCount() + useCount >= gaugeEntity.getEstimateMaintainCount()) {
                    // 更新治具状态为待保养
                    gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.TO_BE_MAINTAINED.getStatus());
                }
                if (gaugeEntity.getUseCount() + useCount >= gaugeEntity.getLifeUpperLimit()) {
                    // 更新治具状态为报废
                    gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SCRAP.getStatus());
                }
                // 保存治具报工记录
                saveGaugeReportRecord(batchEntity, gaugeEntity, useCount);

                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(formatMessage(BatchHandleResponseCode.ORDER_CLOSE_SUCCESS.getMessage(), gaugeCode));
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
        return batchHandleEntity;
    }

    /**
     * 保存治具报工记录
     *
     * @param batchEntity
     * @param gaugeEntity
     * @param useCount
     */
    private void saveGaugeReportRecord(GaugeBatchEntity batchEntity, GaugeEntity gaugeEntity, int useCount) {
        GaugeReportRecordEntity gaugeReportRecordEntity = new GaugeReportRecordEntity();
        gaugeReportRecordEntity.setCategory(batchEntity.getCategory());
        gaugeReportRecordEntity.setReportCount(Long.valueOf(useCount));
        gaugeReportRecordEntity.setUseCount(batchEntity.getUseCount().longValue());
        gaugeReportRecordEntity.setGaugeCode(gaugeEntity.getGaugeCode());
        gaugeReportRecordEntity.setGaugeName(gaugeEntity.getGaugeName());
        gaugeReportRecordRepository.add(gaugeReportRecordEntity);
    }

    private String formatMessage(String prefix, Object... args) {
        return String.format(prefix, args);
    }

    /**
     * 结束维修
     *
     * @param gaugeMaintenanceRecordEntity
     * @param contentIds
     * @param fileDetailsEntity
     */
    @Override
    public void endGaugeMaintenance(GaugeMaintenanceRecordEntity gaugeMaintenanceRecordEntity, List<Integer> contentIds, GaugeFileDetailsEntity fileDetailsEntity) {
        // 每次结束维修的提交需验证该治具是否存在无维修结果的维修记录，如有不允许重复结束维修，提示：请先进行维修确认
        GaugeMaintenanceRecordEntity recordEntity = gaugeMaintenanceRecordService.getOneByCodeAndStatus(gaugeMaintenanceRecordEntity.getGaugeCode());
        Assert.isNull(recordEntity, GaugeResponseCode.GAUGE_MAINTENANCE_RECORD_EXIST);

        GaugeFileEntity fileEntity = new GaugeFileEntity();
        List<GaugeFileDetailsEntity> fileList = new ArrayList<>();
        fileList.add(fileDetailsEntity);
        fileEntity.setFileList(fileList);
        gaugeMaintenanceRecordEntity.setRelatedFile(fileEntity);
        gaugeMaintenanceRecordService.add(gaugeMaintenanceRecordEntity, contentIds);
    }

    /**
     * 维修确认
     *
     * @param gaugeMaintenanceConfirmReq
     */
    @Override
    public void maintenanceConfirm(GaugeMaintenanceConfirmReq gaugeMaintenanceConfirmReq) {
        GaugeMaintenanceRecordEntity recordEntity = gaugeMaintenanceRecordService.getOneByCodeAndStatus(gaugeMaintenanceConfirmReq.getGaugeCode());
        Assert.notNull(recordEntity, GaugeResponseCode.GAUGE_MAINTENANCE_RECORD_NOT_EXIST);

        GaugeFileEntity fileEntity = recordEntity.getRelatedFile();
        List<GaugeFileDetailsEntity> fileList = fileEntity.getFileList();
        fileList.add(gaugeMaintenanceConfirmReq.getFileDetailsEntity());
        fileEntity.setFileList(fileList);
        recordEntity.setRelatedFile(fileEntity);
        recordEntity.setResult(gaugeMaintenanceConfirmReq.getResult());
        gaugeMaintenanceRecordService.edit(recordEntity);

        // 原有的状态修改等逻辑不变
        this.updateGaugeStatus(gaugeMaintenanceConfirmReq.getGaugeCode(), gaugeMaintenanceConfirmReq.getResult());
    }

    public void updateGaugeStatus(String gaugeCode, String result) {
        // 1-ok  0-ng
        if ("1".equals(result)) {
            // 维修结果OK后需做验证：
            // if 当前使用次数 >= 下次保养数 ,治具状态 = 待保养
            GaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
            Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
            if (entity.getUseCount() >= entity.getEstimateMaintainCount()) {
                //更新治具状态为待保养
                gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.TO_BE_MAINTAINED.getStatus());
            } else {
                //更新治具状态为正常
                gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SUCCEED.getStatus());
            }
        } else {
            //更新治具状态为待维修
            gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.TO_BE_REPAIRED.getStatus());
        }
    }

    /**
     * 获取履历表
     *
     * @param gaugeCode
     */
    @Override
    public GaugeResumeEntity getResumeByGaugeCode(String gaugeCode) {
        GaugeResumeEntity gaugeResumeEntity = new GaugeResumeEntity();
        // 治具信息
        GaugeEntity gaugeEntity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        if (ObjectUtil.isNotNull(gaugeEntity)) {
            gaugeResumeEntity.setSheetName(gaugeEntity.getGaugeSheetName());             // 图纸名称
            gaugeResumeEntity.setSheetAddress(gaugeEntity.getGaugeSheetAddress());       // 图纸地址
            gaugeResumeEntity.setMeasurementDataName(gaugeEntity.getMeasurementDataName());        // 量测数据名称
            gaugeResumeEntity.setMeasurementDataAddress(gaugeEntity.getMeasurementDataAddress());     // 量测数据上传地址
        }
        // 验收记录
        List<GaugeAcceptEntity> acceptList = acceptRepository.getLastGaugeAcceptByGaugeCode(gaugeCode);
        if (CollectionUtil.isNotEmpty(acceptList)) {
            gaugeResumeEntity.setAcceptName(acceptList.get(0).getAcceptFileName());             // 验收文件名称
            gaugeResumeEntity.setAcceptAddress(acceptList.get(0).getAcceptFileAddress());       // 验收文件地址
        }
        // 工程试做记录
        List<GaugeEngineerEntity> engineerList = engineerRepository.getLastGaugeEngineerByGaugeCode(gaugeCode);
        if (CollectionUtil.isNotEmpty(engineerList)) {
            gaugeResumeEntity.setEngineerName(engineerList.get(0).getEngineerFileName());             // 工程试做文件名称
            gaugeResumeEntity.setEngineerAddress(engineerList.get(0).getEngineerFileAddress());       // 工程试做文件地址
        }
        return gaugeResumeEntity;
    }

    @Override
    public List<ProductionCodeDetailEntity> getProductionCodesByGaugeCode(String gaugeCode) {
        GaugeCacheEntity gaugeCache = reportMsgCacheService.getGaugeCache(gaugeCode);
        if (ObjectUtil.isNull(gaugeCache)) {
            return null;
        }
        List<ProductionCodeDetailEntity> result = new ArrayList<>();
        List<String> productionCodes = gaugeCache.getProductionCodes();
        for (String productionCode: productionCodes
             ) {
            List<WeldBeforeReportEntity> weldBeforeReportEntities = weldBeforeReportRepository.getByMaterialProductionCode(productionCode);
            if(weldBeforeReportEntities.size() > 0){
                ProductionCodeDetailEntity productionCodeDetailEntity =  weldBeforeReportConverter.entityToDetailEntity(weldBeforeReportEntities.get(0));
                result.add(productionCodeDetailEntity);
            }
        }

        return result;
    }

    @Override
    public List<ProductionCodeCheckDetailEntity> checkReportPointPosition(String gaugeCode) {
        GaugeCacheEntity gaugeCache = reportMsgCacheService.getGaugeCache(gaugeCode);
        if (ObjectUtil.isNull(gaugeCache)) {
            return null;
        }
        List<ProductionCodeCheckDetailEntity> result = new ArrayList<>();
        List<String> productionCodes = gaugeCache.getProductionCodes();
        for (String productionCode: productionCodes
        ) {
            MaterialProduceReportEntity materialProduceReportEntity = materialProduceReportRepository.getWeldReportByMaterialProductionCode(productionCode);
            ProductionCodeCheckDetailEntity productionCodeDetailEntity = new ProductionCodeCheckDetailEntity();
            productionCodeDetailEntity.setGaugeCode(gaugeCode);
            productionCodeDetailEntity.setMaterialProductionCode(productionCode);
            if(ObjectUtil.isNull(materialProduceReportEntity)){
                productionCodeDetailEntity.setResult(false);
            }else{
                if (1 == materialProduceReportEntity.getResult()){
                    productionCodeDetailEntity.setResult(true);
                }else{
                    productionCodeDetailEntity.setResult(false);
                }

            }

            result.add(productionCodeDetailEntity);
        }

        return result;
    }
}