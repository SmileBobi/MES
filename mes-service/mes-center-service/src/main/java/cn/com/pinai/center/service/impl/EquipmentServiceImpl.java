package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.EquipmentCensusReportOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentNgTrendOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentOutputDetailsOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.converter.EquipmentConverter;
import cn.com.pinai.center.enums.CheckTypeEnum;
import cn.com.pinai.center.enums.ShiftTypeEnum;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.ProductionKanbanRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.TimeIntervalHelper;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.relation.InjectRelation;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@BatchTypeAnnotation(BatchTypeEnum.EQUIPMENT)
@Slf4j
public class EquipmentServiceImpl implements EquipmentServiceI, BatchHandler<EquipmentEntity> {

    @Resource
    private EquipmentRepository equipmentRepository;

    @Resource
    private ProductionLineRepositoty productionLineRepositoty;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private EquipmentConverter equipmentConverter;

    @Resource
    private ProductionKanbanRepository productionKanbanRepository;

    @Override
    public void add(EquipmentEntity entity) {
        String equipmentId = entity.getEquipmentId();
        EquipmentEntity equipment = equipmentRepository.getEntityByEquipmentId(equipmentId);
        Assert.isNull(equipment, EquipmentResponseCode.EQUIPMENT_EXIST, equipmentId);
        this.getProductionLineEntity(entity);
        equipmentRepository.add(entity);
    }

    @Override
    public void edit(EquipmentEntity entity) {
        this.getProductionLineEntity(entity);
        equipmentRepository.edit(entity);
    }

    @Override
    public void delete(String equipmentId) {
        EquipmentEntity entity = equipmentRepository.getEntityByEquipmentId(equipmentId);
        Assert.notNull(entity, EquipmentResponseCode.EQUIPMENT_NO_EXIST);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), EquipmentResponseCode.DELETE_REVIEW, equipmentId);
        //TODO:判断下游数据
        equipmentRepository.delete(equipmentId);
    }

    @Override
    public PageResult<EquipmentEntity> pageQuery(EquipmentQueryEntity entity) {
        PageResult<EquipmentEntity> pageResult = equipmentRepository.pageQuery(entity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<EquipmentEntity> getMayBindEquipment() {
        return equipmentRepository.getMayBindEquipment();
    }

    @Override
    public List<EquipmentEntity> listAvailableByMachineType(String machineTypeId) {
        // 先根据机种，获取所有产线
        List<ProductionLineEntity> productionLineEntities = productionLineRepositoty.listByMachineTypeId(machineTypeId);
        List<String> productionLineIds = productionLineEntities.stream()
                .map(ProductionLineEntity::getProductionLineId)
                .collect(Collectors.toList());
        EquipmentQueryEntity equipmentQueryEntity = new EquipmentQueryEntity();
        equipmentQueryEntity.setProductionLineIds(productionLineIds);
        equipmentQueryEntity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        return equipmentRepository.list(equipmentQueryEntity);
    }

    @Override
    public EquipmentEntity getEquipmentByEquipmentId(String equipmentId) {
        return equipmentRepository.getReviewEntity(equipmentId);
    }

    @Override
    public EquipmentEntity checkEntityExist(String identifyingId) {
        EquipmentEntity entity = equipmentRepository.getEntityByEquipmentId(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        return entity;
    }

    @Override
    public void batchReviewHandler(EquipmentEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(equipmentRepository.review(identifyingId), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchAgainstReviewHandler(EquipmentEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(equipmentRepository.againstReview(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_ERROR);
    }

    @Override
    public void batchDeleteHandler(EquipmentEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.DELETE_REVIEW, identifyingId);
        //TODO:判断下游数据
        Assert.isTrue(equipmentRepository.delete(identifyingId), BatchHandleResponseCode.DELETE_ERROR, identifyingId);
    }

    private void getProductionLineEntity(EquipmentEntity entity) {
        String productionLineId = entity.getProductionLineId();
        ProductionLineEntity productionLineEntity = productionLineRepositoty.getReviewEntityByProductionLinId(productionLineId);
        Assert.notNull(entity, EquipmentResponseCode.PRODUCTION_IS_NULL, productionLineId);
        entity.setProductionLineId(productionLineEntity.getProductionLineId());
        entity.setProductionLineName(productionLineEntity.getName());
    }

    @Override
    public List<EquipmentEntity> queryAll() {
        return equipmentRepository.queryAll();
    }

    @Override
    public List<EquipmentEntity> listAvailable() {
        EquipmentQueryEntity equipmentQueryEntity = new EquipmentQueryEntity();
        equipmentQueryEntity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        return equipmentRepository.list(equipmentQueryEntity);
    }

    @Override
    public Response check(CheckEntity checkEntity) {
        //设备校验
        if (!CheckTypeEnum.CHECK_EQUIPMENT.getType().equals(checkEntity.getType())) {
            return Response.fail(EquipmentResponseCode.CHECK_TYPE_INCORRECT);
        }

        EquipmentEntity entity = equipmentRepository.getEntityByEquipmentId(checkEntity.getCode());

        if (!ObjectUtil.isNotNull(entity)) {
            return Response.fail(EquipmentResponseCode.EQUIPMENT_NO_EXIST);
        }

        //未审核
        if (!CheckStatusType.CHECKED.equals(entity.getStatus())) {
            return Response.fail(EquipmentResponseCode.EQUIPMENT_NO_REVIEW);
        }

        return Response.OK_VOID;
    }

    @Override
    public Response<PageResult<EquipmentCensusReportOutInfo>> excellentRateCensus(CensusQueryEntity censusQueryEntity) {

        if (StringUtils.isBlank(censusQueryEntity.getEquipmentId())) {
            return Response.ok(null);
        }

        EquipmentQueryEntity equipmentQueryEntity = equipmentConverter.CQEntityToEQEntity(censusQueryEntity);
        equipmentQueryEntity.setCreateTimeInterval(null);
        PageResult<EquipmentEntity> equipmentEntityPageResult = equipmentRepository.pageQuery(equipmentQueryEntity);

        List<EquipmentEntity> data = equipmentEntityPageResult.getData();
        List<EquipmentCensusReportOutInfo> outputs = new ArrayList<>();
        for (EquipmentEntity equipmentEntity :
                data) {

            EquipmentCensusReportOutInfo output = equipmentConverter.entityToCensusOut(equipmentEntity);
            output.setExcellentRate(materialProduceReportRepository.excellentRateCensus(equipmentConverter.CQReqToRCQueryEntity(equipmentEntity, censusQueryEntity)) * 100);
            outputs.add(output);
        }

        PageResult<EquipmentCensusReportOutInfo> result = new PageResult<>();
        result.setData(outputs);
        result.setTotal(equipmentEntityPageResult.getTotal());
        result.setPageSize(equipmentEntityPageResult.getPageSize());
        result.setPageIndex(equipmentEntityPageResult.getPageIndex());

        return Response.ok(result);
    }

    @Override
    public Response<List<EquipmentCensusReportOutInfo>> excellentRateCensusList(CensusQueryEntity censusQueryEntity) {

        if (StringUtils.isBlank(censusQueryEntity.getEquipmentId())) {
            return Response.ok(null);
        }

        EquipmentQueryEntity equipmentQueryEntity = equipmentConverter.CQEntityToEQEntity(censusQueryEntity);
        equipmentQueryEntity.setCreateTimeInterval(null);
        List<EquipmentEntity> equipmentEntityPageResult = equipmentRepository.listQuery(equipmentQueryEntity);

        List<EquipmentCensusReportOutInfo> outputs = new ArrayList<>();
        for (EquipmentEntity equipmentEntity :equipmentEntityPageResult) {

            EquipmentCensusReportOutInfo output = equipmentConverter.entityToCensusOut(equipmentEntity);
            output.setExcellentRate(materialProduceReportRepository.excellentRateCensus(equipmentConverter.CQReqToRCQueryEntity(equipmentEntity, censusQueryEntity)) * 100);
            outputs.add(output);
        }

        return Response.ok(outputs);
    }

    @Override
    public Response<List<EquipmentOutputDetailsOutInfo>> outputDetailsCensus(EquipmentOutputQueryEntity entity) {
        if (entity.getEquipmentOutput().size() <= 0) {
            return Response.ok(null);
        }
        //获取当前时间
        Date currentDate = new Date();
        Boolean shiftBStart = currentDate.after(DateHelper.asDate(entity.getShiftBStartTime()));
        List<EquipmentOutputDetailsOutInfo> outInfos = Collections.synchronizedList(new ArrayList<>());
        List<String> equipments = entity.getEquipmentOutput();

        equipments.parallelStream().forEach(equipment -> {
            EquipmentEntity equipmentEntity = equipmentRepository.getEntityByEquipmentId(equipment);
            Assert.notNull(equipmentEntity, BasicDataResponseCode.EQUIPMENT_IS_NULL, equipment);

            //A班
            ReportCensusQueryEntity shiftAQueryEntity = equipmentConverter.EOQueryEntityToRCAQueryEntity(entity);
            shiftAQueryEntity.setEquipmentId(equipment);
            ReportCensusEntity shiftACensus = materialProduceReportRepository.getReportCensus(shiftAQueryEntity);
            EquipmentOutputDetailsOutInfo shiftAOutInfo = equipmentConverter.RCEntityToOutInfo(shiftACensus);
            shiftAOutInfo.setBadRate(shiftACensus.getBadRate());
            shiftAOutInfo.setEquipmentId(equipment);
            shiftAOutInfo.setShift(ShiftTypeEnum.SHIFT_A.getCode());
            shiftAOutInfo.setEquipmentName(equipmentEntity.getName());
            outInfos.add(shiftAOutInfo);

            //B班
            if (shiftBStart) {
                ReportCensusQueryEntity shiftBQueryEntity = equipmentConverter.EOQueryEntityToRCBQueryEntity(entity);
                shiftBQueryEntity.setEquipmentId(equipment);
                ReportCensusEntity shiftBCensus = materialProduceReportRepository.getReportCensus(shiftBQueryEntity);
                EquipmentOutputDetailsOutInfo shiftBOutInfo = equipmentConverter.RCEntityToOutInfo(shiftBCensus);
                shiftAOutInfo.setBadRate(shiftACensus.getBadRate());
                shiftBOutInfo.setEquipmentId(equipment);
                shiftBOutInfo.setShift(ShiftTypeEnum.SHIFT_B.getCode());
                shiftBOutInfo.setEquipmentName(equipmentEntity.getName());
                outInfos.add(shiftBOutInfo);
            }
        });

        List<EquipmentOutputDetailsOutInfo> outInfoOrder = Collections.synchronizedList(new ArrayList<>());
        outInfos.parallelStream().forEach(outInfo -> {
            if(ShiftTypeEnum.SHIFT_A.getCode().equals(outInfo.getShift())){
                outInfoOrder.add(outInfo);
            }
        });
        outInfos.parallelStream().forEach(outInfo -> {
            if(ShiftTypeEnum.SHIFT_B.getCode().equals(outInfo.getShift())){
                outInfoOrder.add(outInfo);
            }
        });
        return Response.ok(outInfos);
    }

    @Override
    public Response<List<EquipmentNgTrendOutInfo>> ngTrendCensus(EquipmentNgTrendQueryEntity equipmentNgTrendQueryEntity) {
        final LocalDateTime statisticsStartTime = equipmentNgTrendQueryEntity.getStatisticsStartTime();
        final String machineTypeId = equipmentNgTrendQueryEntity.getMachineTypeId();
        //时间间隔2h
        final Integer timeInterval = 2;
        //12组时间间隔
        final Integer num = 12;
        List<EquipmentNgTrendOutInfo> outInfos = new ArrayList<>();
        List<ReportCensusQueryEntity> timeIntervalList =  new TimeIntervalHelper<ReportCensusQueryEntity>().getTimeIntervalList(statisticsStartTime, timeInterval, num, ReportCensusQueryEntity.class);
        List<String> equipmentNgTrend = equipmentNgTrendQueryEntity.getEquipmentNgTrend();
        //获取当前时间
        Date currentDate = new Date();
        equipmentNgTrend.forEach(equipment -> {
            EquipmentEntity equipmentEntity = equipmentRepository.getEntityByEquipmentId(equipment);
            Assert.notNull(equipmentEntity, BasicDataResponseCode.EQUIPMENT_IS_NULL, equipment);

            EquipmentNgTrendOutInfo outInfo = new EquipmentNgTrendOutInfo();
            outInfo.setEquipmentId(equipment);
            outInfo.setEquipmentName(equipmentEntity.getName());

            //设备不良趋势
            int[] data = new int[num+1];
            //第一个节点默认为0
            data[0] = 0;
            for (int i = 0; i < num; i++) {
                ReportCensusQueryEntity entity = timeIntervalList.get(i);
                if(currentDate.after(DateHelper.asDate(entity.getStartTime()))){
                    entity.setMachineTypeId(machineTypeId);
                    entity.setEquipmentId(equipment);
                    ReportCensusEntity reportCensusEntity = materialProduceReportRepository.getReportCensus(entity);
                    data[i+1] = reportCensusEntity.getBadRate();
                }else{
                    data[i+1] = 0;
                }
            }
            outInfo.setData(data);
            outInfos.add(outInfo);
        });
        return Response.ok(outInfos);
    }

    @Override
    public List<EquipmentEntity> listLaserWeldAvailable() {
        return equipmentRepository.listLaserWeldAvailable();
    }

    @Override
    public List<EquipmentEntity> listCCDAvailable() {
        return equipmentRepository.listCCDAvailable();
    }
}
