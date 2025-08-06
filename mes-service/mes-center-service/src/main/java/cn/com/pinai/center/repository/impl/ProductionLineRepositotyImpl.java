package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ProductionLineDO;
import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.ProductionLineQueryEntity;
import cn.com.pinai.center.converter.ProductionLineConverter;
import cn.com.pinai.center.mapper.ProductionLineMapper;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class ProductionLineRepositotyImpl extends ServiceImpl<ProductionLineMapper, ProductionLineDO> implements ProductionLineRepositoty {

    @Resource
    private ProductionLineConverter productionLineConverter;

    @Override
    public PageResult<ProductionLineEntity> pageQuery(ProductionLineQueryEntity entity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        queryWrapper.orderByDesc(ProductionLineDO::getCreateTime);
        Page<ProductionLineDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return productionLineConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public boolean delete(String productionLineId) {
        LambdaQueryWrapper<ProductionLineDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ProductionLineDO::getProductionLineId, productionLineId);
        return super.remove(wrapper);
    }

    @Override
    public void edit(ProductionLineEntity entity) {
        LambdaUpdateWrapper<ProductionLineDO> updateWrapper = Wrappers.lambdaUpdate();
        ProductionLineDO productionLineDO = productionLineConverter.entityToDo(entity);
        updateWrapper.eq(ProductionLineDO::getProductionLineId, productionLineDO.getProductionLineId());
        updateWrapper.set(ProductionLineDO::getMachineTypeId, productionLineDO.getMachineTypeId());
        updateWrapper.set(ProductionLineDO::getName, productionLineDO.getName());
        updateWrapper.set(ProductionLineDO::getRemark, productionLineDO.getRemark());
        super.update(updateWrapper);
    }

    @Override
    public void add(ProductionLineEntity entity) {
        super.save(productionLineConverter.entityToDo(entity));
    }

    @Override
    public List<ProductionLineEntity> allProductionLine() {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = Wrappers.lambdaQuery(ProductionLineDO.class);
        queryWrapper.eq(ProductionLineDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return productionLineConverter.dosToEntities(list(queryWrapper));
    }

    @Override
    public List<ProductionLineEntity> listByMachineTypeId(String machineTypeId) {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = Wrappers.lambdaQuery(ProductionLineDO.class);
        queryWrapper.eq(ProductionLineDO::getMachineTypeId, machineTypeId);
        queryWrapper.eq(ProductionLineDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return productionLineConverter.dosToEntities(list(queryWrapper));
    }

    @Override
    public ProductionLineEntity getReviewEntityByProductionLinId(String productionLineId) {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = Wrappers.lambdaQuery(ProductionLineDO.class);
        queryWrapper.eq(ProductionLineDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        queryWrapper.eq(ProductionLineDO::getProductionLineId, productionLineId);
        return productionLineConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ProductionLineEntity getEntityByProductionLinId(String productionLineId) {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = Wrappers.lambdaQuery(ProductionLineDO.class);
        queryWrapper.eq(ProductionLineDO::getProductionLineId, productionLineId);
        return productionLineConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public Boolean getResultByMachineTypeId(String machineTypeId) {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = Wrappers.lambdaQuery(ProductionLineDO.class);
        queryWrapper.eq(ProductionLineDO::getMachineTypeId, machineTypeId);
        return CollUtil.isNotEmpty(list(queryWrapper));
    }

    @Override
    public boolean editStatus(Integer status, String productionLineId) {
        LambdaUpdateWrapper<ProductionLineDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(ProductionLineDO::getStatus, status);
        return this.commonEdit(updateWrapper, productionLineId);
    }

    @Override
    public boolean review(String identifyingId) {
        return this.editStatus(ReviewStatusEnum.SUCCEED.getStatus(), identifyingId);
    }

    @Override
    public boolean againstReview(String identifyingId) {
        return this.editStatus(ReviewStatusEnum.FAIL.getStatus(), identifyingId);
    }

    private boolean commonEdit(LambdaUpdateWrapper<ProductionLineDO> updateWrapper, String productionLineId) {
        updateWrapper.eq(ProductionLineDO::getProductionLineId, productionLineId);
        return super.update(new ProductionLineDO(),updateWrapper);
    }

    @Override
    public ProductionLineEntity getOneByName(String name) {
        LambdaQueryWrapper<ProductionLineDO> queryWrapper = Wrappers.lambdaQuery(ProductionLineDO.class);
        queryWrapper.eq(ProductionLineDO::getName, name);
        return productionLineConverter.doToEntity(super.getOne(queryWrapper));
    }
}
