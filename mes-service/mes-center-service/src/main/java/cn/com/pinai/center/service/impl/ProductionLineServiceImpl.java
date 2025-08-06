package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.ProductionLineQueryEntity;
import cn.com.pinai.center.constant.ProductionLineResponseCode;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.service.ProductionLineServiceI;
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

@Service
@BatchTypeAnnotation(BatchTypeEnum.PRODUCTION_LINE)
public class ProductionLineServiceImpl implements BatchHandler<ProductionLineEntity>, ProductionLineServiceI {

    @Autowired
    private ProductionLineRepositoty productionLineRepositoty;

    @Autowired
    private MachineTypeRepository machineTypeRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Autowired
    private IdGenerator idGenerator;

    @Override
    public ProductionLineEntity add(ProductionLineEntity entity) {
        this.getMachineTypeEntity(entity);
        entity.setProductionLineId(idGenerator.generateProductionLineId());
        productionLineRepositoty.add(entity);
        return entity;
    }

    @Override
    public void edit(ProductionLineEntity entity) {
        this.getMachineTypeEntity(entity);
        productionLineRepositoty.edit(entity);
    }

    @Override
    public void delete(String productionLineId) {
        ProductionLineEntity entity = productionLineRepositoty.getEntityByProductionLinId(productionLineId);
        Assert.notNull(entity, ProductionLineResponseCode.PRODUCTION_LINE_IS_NULL, productionLineId);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), ProductionLineResponseCode.PRODUCTION_LINE_ALREADY_REVIEW_SUCCESS, productionLineId);
        productionLineRepositoty.delete(productionLineId);
    }

    @Override
    public PageResult<ProductionLineEntity> pageQuery(ProductionLineQueryEntity entity, PageQueryEntity pageQueryEntity) {
        PageResult<ProductionLineEntity> pageResult = productionLineRepositoty.pageQuery(entity, pageQueryEntity);
        List<MachineTypeEntity> machineTypeList = machineTypeRepository.allMachineType();
        for (ProductionLineEntity productionLineEntity : pageResult.getData()) {
            machineTypeList.stream().filter(machineTypeEntity -> machineTypeEntity.getMachineTypeId().equals(productionLineEntity.getMachineTypeId())).findFirst().ifPresent(data -> productionLineEntity.setMachineTypeName(data.getName()));
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<ProductionLineEntity> allProductionLine() {
        return productionLineRepositoty.allProductionLine();
    }

    @Override
    public ProductionLineEntity checkEntityExist(String identifyingId) {
        ProductionLineEntity entity = productionLineRepositoty.getEntityByProductionLinId(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL);
        return entity;
    }

    @Override
    public void batchReviewHandler(ProductionLineEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(productionLineRepositoty.review(identifyingId), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchAgainstReviewHandler(ProductionLineEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isFalse(equipmentRepository.getResultByProductionLineId(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_RELEVANCE, identifyingId);
        Assert.isTrue(productionLineRepositoty.againstReview(identifyingId), BatchHandleResponseCode.AGAINST_REVIEW_ERROR);
    }

    @Override
    public void batchDeleteHandler(ProductionLineEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.DELETE_REVIEW, identifyingId);
        Assert.isFalse(equipmentRepository.getResultByProductionLineId(identifyingId), BatchHandleResponseCode.DELETE_ASSOCIATED, identifyingId);
        Assert.isTrue(productionLineRepositoty.delete(identifyingId), BatchHandleResponseCode.DELETE_ERROR);
    }

    private void getMachineTypeEntity(ProductionLineEntity entity) {
        String machineTypeId = entity.getMachineTypeId();
        MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeId(machineTypeId);
        Assert.notNull(machineTypeEntity, ProductionLineResponseCode.MACHINE_TYPE_IS_NULL, machineTypeId);
        entity.setMachineTypeId(machineTypeEntity.getMachineTypeId());
        entity.setMachineTypeName(machineTypeEntity.getName());
    }

    @Override
    public List<ProductionLineEntity> listAvailableByMachineType(String machineTypeId) {
        return productionLineRepositoty.listByMachineTypeId(machineTypeId);
    }

    @Override
    public ProductionLineEntity getOneByProductionLineId(String productionLineId) {
        return productionLineRepositoty.getReviewEntityByProductionLinId(productionLineId);
    }

    @Override
    public ProductionLineEntity getOneByName(String name) {
        return productionLineRepositoty.getOneByName(name);
    }
}
