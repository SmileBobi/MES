package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.bean.entity.WorkshopQueryEntity;
import cn.com.pinai.center.constant.WorkshopResponseCode;
import cn.com.pinai.center.repository.FactoryRepository;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.repository.WorkshopRepository;
import cn.com.pinai.center.service.WorkshopServiceI;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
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

/**
 * 车间服务impl
 *
 * @author pinai
 * @date 2021/12/17
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.WORK_SHOP)
public class WorkshopServiceImpl implements WorkshopServiceI, BatchHandler<WorkshopEntity> {

    @Autowired
    private WorkshopRepository workshopRepository;

    @Autowired
    private FactoryRepository factoryRepository;

    @Autowired
    private MachineTypeRepository machineTypeRepository;

    @Autowired
    private IdGenerator idGenerator;

    @Override
    public void add(WorkshopEntity workshopEntity) {
        this.getFactoryEntity(workshopEntity);
        workshopEntity.setWorkshopId(idGenerator.generateWorkshopId());
        workshopRepository.add(workshopEntity);
    }

    @Override
    public void edit(WorkshopEntity workshopEntity) {
        this.getFactoryEntity(workshopEntity);
        workshopRepository.edit(workshopEntity);
    }

    @Override
    public boolean delete(String workshopId) {
        WorkshopEntity entity = workshopRepository.getEntityByWorkshopId(workshopId);
        Assert.notNull(entity, WorkshopResponseCode.WORKSHOP_IS_NULL, workshopId);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), WorkshopResponseCode.WORKSHOP_REVIEW_SUCCESS, workshopId);
        Assert.isFalse(machineTypeRepository.getEntityByWorkshopId(workshopId), WorkshopResponseCode.DOWNSTREAM_MACHINE_TYPE_INFO, workshopId);
        return workshopRepository.delete(workshopId);
    }

    @Override
    public PageResult<WorkshopEntity> pageQuery(WorkshopQueryEntity workshopQueryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<WorkshopEntity> pageResult = workshopRepository.pageQuery(workshopQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<WorkshopEntity> allWorkshop() {
        return workshopRepository.allWorkshop();
    }

    @Override
    public WorkshopEntity checkEntityExist(String identifyingId) {
        WorkshopEntity workshop = workshopRepository.getEntityByWorkshopId(identifyingId);
        Assert.notNull(workshop, WorkshopResponseCode.WORKSHOP_IS_NULL, identifyingId);
        return workshop;
    }

    @Override
    public void batchReviewHandler(WorkshopEntity workshopEntity, String identifyingId) {
        Assert.isFalse(workshopEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(workshopRepository.review(identifyingId), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchAgainstReviewHandler(WorkshopEntity workshopEntity, String identifyingId) {
        Assert.isFalse(workshopEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isFalse(machineTypeRepository.getEntityByWorkshopId(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_RELEVANCE, identifyingId);
        Assert.isTrue(workshopRepository.againstReview(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_ERROR);
    }

    @Override
    public void batchDeleteHandler(WorkshopEntity workshopEntity, String identifyingId) {
        Assert.isFalse(workshopEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.DELETE_REVIEW, identifyingId);
        Assert.isFalse(machineTypeRepository.getEntityByWorkshopId(identifyingId), WorkshopResponseCode.DOWNSTREAM_MACHINE_TYPE_INFO, identifyingId);
        Assert.isTrue(workshopRepository.delete(identifyingId), BatchHandleResponseCode.DELETE_ERROR);
    }

    private void getFactoryEntity(WorkshopEntity entity) {
        String factoryId = entity.getFactoryId();
        FactoryEntity factoryEntity = factoryRepository.getEntityByFactoryId(factoryId);
        Assert.notNull(factoryEntity, WorkshopResponseCode.FACTORY_IS_NULL, factoryId);
        entity.setFactoryId(factoryEntity.getCode());
        entity.setFactoryName(factoryEntity.getName());
    }
}
