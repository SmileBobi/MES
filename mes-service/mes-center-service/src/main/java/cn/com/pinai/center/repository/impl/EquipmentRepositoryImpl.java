package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.EquipmentDO;
import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.bean.entity.EquipmentQueryEntity;
import cn.com.pinai.center.converter.EquipmentConverter;
import cn.com.pinai.center.enums.EquipmentBindStatusEnum;
import cn.com.pinai.center.mapper.EquipmentMapper;
import cn.com.pinai.center.repository.EquipmentRepository;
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
public class EquipmentRepositoryImpl extends ServiceImpl<EquipmentMapper, EquipmentDO> implements EquipmentRepository {


    @Resource
    private EquipmentConverter equipmentConverter;

    @Override
    public boolean add(EquipmentEntity entity) {
        return super.save(equipmentConverter.entityToDo(entity));
    }

    @Override
    public boolean edit(EquipmentEntity entity) {
        EquipmentDO equipmentDO = equipmentConverter.entityToDo(entity);
        LambdaUpdateWrapper<EquipmentDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(EquipmentDO::getEquipmentId, equipmentDO.getEquipmentId());
        updateWrapper.set(EquipmentDO::getName, equipmentDO.getName());
        updateWrapper.set(EquipmentDO::getProductionLineId, equipmentDO.getProductionLineId());
        updateWrapper.set(EquipmentDO::getProductionLineName, equipmentDO.getProductionLineName());
        updateWrapper.set(EquipmentDO::getRemark, equipmentDO.getRemark());
        updateWrapper.set(EquipmentDO::getLowerLimit, equipmentDO.getLowerLimit());
        return super.update(new EquipmentDO(), updateWrapper);
    }

    @Override
    public boolean delete(String equipmentId) {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(EquipmentDO::getEquipmentId, equipmentId);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<EquipmentEntity> pageQuery(EquipmentQueryEntity entity) {
        LambdaQueryWrapper<EquipmentDO> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByDesc(EquipmentDO::getCreateTime);
        Page<EquipmentDO> page = new Page<>(entity.getPageIndex(), entity.getPageSize());
        return equipmentConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public List<EquipmentEntity> listQuery(EquipmentQueryEntity entity) {
        LambdaQueryWrapper<EquipmentDO> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByDesc(EquipmentDO::getCreateTime);
        wrapper.last(" limit 500000");
        return equipmentConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public boolean getResultByProductionLineId(String productionLineId) {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(EquipmentDO::getProductionLineId, productionLineId);
        return CollUtil.isNotEmpty(list(wrapper));
    }

    @Override
    public EquipmentEntity getEntityByEquipmentId(String identifyingId) {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(EquipmentDO::getEquipmentId, identifyingId);
        return equipmentConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public EquipmentEntity getReviewEntity(String identifyingId) {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(EquipmentDO::getEquipmentId, identifyingId);
        wrapper.eq(EquipmentDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return equipmentConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public boolean editStatus(Integer status, String equipmentId) {
        LambdaUpdateWrapper<EquipmentDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(EquipmentDO::getStatus, status);
        return this.commonEdit(updateWrapper, equipmentId);
    }

    @Override
    public boolean review(String equipmentId) {
        return this.editStatus(ReviewStatusEnum.SUCCEED.getStatus(), equipmentId);
    }

    @Override
    public boolean againstReview(String equipmentId) {
        return this.editStatus(ReviewStatusEnum.FAIL.getStatus(), equipmentId);
    }

    @Override
    public List<EquipmentEntity> getMayBindEquipment() {
        LambdaQueryWrapper<EquipmentDO> queryWrapper = Wrappers.lambdaQuery(EquipmentDO.class);
        queryWrapper.eq(EquipmentDO::getBindStatus, EquipmentBindStatusEnum.NO.getStatus());
        queryWrapper.eq(EquipmentDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return equipmentConverter.dosToEntities(this.list(queryWrapper));
    }

    @Override
    public List<EquipmentEntity> list(EquipmentQueryEntity equipmentQueryEntity) {
        LambdaQueryWrapper<EquipmentDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(equipmentQueryEntity);
        return equipmentConverter.dosToEntities(this.list(queryWrapper));
    }

    private boolean commonEdit(LambdaUpdateWrapper<EquipmentDO> updateWrapper, String equipmentId) {
        updateWrapper.eq(EquipmentDO::getEquipmentId, equipmentId);
        return super.update(new EquipmentDO(), updateWrapper);
    }

    @Override
    public List<EquipmentEntity> queryAll() {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        return equipmentConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public List<EquipmentEntity> listLaserWeldAvailable() {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        wrapper.like(EquipmentDO::getEquipmentId,"JGHJ");
        wrapper.like(EquipmentDO::getName,"激光焊接");
        return equipmentConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public List<EquipmentEntity> listCCDAvailable() {
        LambdaQueryWrapper<EquipmentDO> wrapper = Wrappers.lambdaQuery();
        wrapper.like(EquipmentDO::getEquipmentId,"CCD");
        wrapper.like(EquipmentDO::getName,"CCD");
        return equipmentConverter.dosToEntities(super.list(wrapper));
    }
}
