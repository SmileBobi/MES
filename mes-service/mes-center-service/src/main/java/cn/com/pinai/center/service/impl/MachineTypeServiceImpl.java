package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.constant.MachineTypeResponseCode;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.repository.WorkshopRepository;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.core.bean.entity.*;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@BatchTypeAnnotation(BatchTypeEnum.MACHINE_TYPE)
public class MachineTypeServiceImpl implements MachineTypeServiceI, BatchHandler<MachineTypeEntity> {

    @Autowired
    private MachineTypeRepository machineTypeRepository;

    @Autowired
    private WorkshopRepository workshopRepository;

    @Autowired
    private ProductionLineRepositoty productionLineRepositoty;

    @Autowired
    private IdGenerator idGenerator;

    @Override
    public void add(MachineTypeEntity typeEntity) {
        this.getWorkshop(typeEntity);
        //检测重复
        MachineTypeEntity entity = machineTypeRepository.getEntityByMachineTypeName(typeEntity.getName());
        Assert.isNull(entity, MachineTypeResponseCode.MACHINE_TYPE_IS_EXISTS, typeEntity.getName());
        typeEntity.setMachineTypeId(idGenerator.generateMachineTypeId());
        machineTypeRepository.add(typeEntity);
    }

    @Override
    public void edit(MachineTypeEntity entity) {
        this.getWorkshop(entity);
        machineTypeRepository.edit(entity);
    }

    @Override
    public void delete(String machineTypeId) {
        MachineTypeEntity entity = machineTypeRepository.getEntityByMachineTypeId(machineTypeId);
        Assert.notNull(entity, MachineTypeResponseCode.MACHINE_TYPE_IS_NULL, machineTypeId);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.DELETE_REVIEW, machineTypeId);
        Assert.isFalse(productionLineRepositoty.getResultByMachineTypeId(machineTypeId), BatchHandleResponseCode.DELETE_ASSOCIATED, machineTypeId);
        machineTypeRepository.delete(machineTypeId);
    }

    @Override
    public PageResult<MachineTypeEntity> pageQuery(MachineTypeQueryEntity entity, PageQueryEntity pageQueryEntity) {
        PageResult<MachineTypeEntity> pageResult = machineTypeRepository.pageQuery(entity, pageQueryEntity);
        for (MachineTypeEntity machine : pageResult.getData()) {
            machine.setStatusDesc(ReviewStatusEnum.getDescByStatus(machine.getStatus()));
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<MachineTypeEntity> allMachineType() {
        return machineTypeRepository.allMachineType();
    }

    @Override
    public void batchDeleteHandler(MachineTypeEntity machineTypeEntity, String identifyingId) {
        Assert.isFalse(machineTypeEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.DELETE_REVIEW, identifyingId);
        Assert.isFalse(productionLineRepositoty.getResultByMachineTypeId(identifyingId), BatchHandleResponseCode.DELETE_ASSOCIATED, identifyingId);
        Assert.isTrue(machineTypeRepository.delete(identifyingId), BatchHandleResponseCode.DELETE_ERROR);
    }

    @Override
    public void batchReviewHandler(MachineTypeEntity machineTypeEntity, String identifyingId) {
        Assert.isFalse(machineTypeEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(machineTypeRepository.review(identifyingId), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchAgainstReviewHandler(MachineTypeEntity machineTypeEntity, String identifyingId) {
        Assert.isFalse(machineTypeEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isFalse(productionLineRepositoty.getResultByMachineTypeId(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_RELEVANCE, identifyingId);
        Assert.isTrue(machineTypeRepository.againstReview(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_ERROR);
    }

    @Override
    public MachineTypeEntity checkEntityExist(String identifyingId) {
        MachineTypeEntity entity = machineTypeRepository.getEntityByMachineTypeId(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL);
        return entity;
    }

    private void getWorkshop(MachineTypeEntity entity) {
        String workshopId = entity.getWorkshopId();
        WorkshopEntity workshop = workshopRepository.getEntityByWorkshopId(workshopId);
        Assert.notNull(workshop, MachineTypeResponseCode.WORKSHOP_IS_NULL, workshopId);
        entity.setWorkshopId(workshop.getWorkshopId());
        entity.setWorkshopName(workshop.getName());
    }

    @Override
    public MachineTypeEntity getEntityByMachineTypeName(String machineTypeName) {
        return machineTypeRepository.getEntityByMachineTypeName(machineTypeName);
    }

    @Override
    public List<MachineTypeEntity> listAvailable() {
        MachineTypeQueryEntity machineTypeQueryEntity = new MachineTypeQueryEntity();
        machineTypeQueryEntity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        return machineTypeRepository.list(machineTypeQueryEntity);
    }
}
