package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MachineTypeDO;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.center.converter.MachineTypeConverter;
import cn.com.pinai.center.mapper.MachineTypeMapper;
import cn.com.pinai.center.repository.MachineTypeRepository;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MachineTypeRepositoryImpl extends ServiceImpl<MachineTypeMapper, MachineTypeDO> implements MachineTypeRepository {

    @Autowired
    private MachineTypeConverter machineTypeConverter;

    @Override
    public void add(MachineTypeEntity entity) {
        super.save(machineTypeConverter.entityToDo(entity));
    }

    @Override
    public void edit(MachineTypeEntity entity) {
        LambdaUpdateWrapper<MachineTypeDO> updateWrapper = Wrappers.lambdaUpdate();
        MachineTypeDO machineTypeDO = machineTypeConverter.entityToDo(entity);
        updateWrapper.eq(MachineTypeDO::getMachineTypeId, machineTypeDO.getMachineTypeId());
        updateWrapper.set(MachineTypeDO::getName, machineTypeDO.getName());
        updateWrapper.set(MachineTypeDO::getRemark, machineTypeDO.getRemark());
        updateWrapper.set(MachineTypeDO::getWorkshopId, machineTypeDO.getWorkshopId());
        updateWrapper.set(MachineTypeDO::getWorkshopName, machineTypeDO.getWorkshopName());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String machineTypeId) {
        LambdaQueryWrapper<MachineTypeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MachineTypeDO::getMachineTypeId, machineTypeId);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<MachineTypeEntity> pageQuery(MachineTypeQueryEntity entity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MachineTypeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        queryWrapper.orderByDesc(MachineTypeDO::getCreateTime);
        Page<MachineTypeDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return machineTypeConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<MachineTypeEntity> allMachineType() {
        return machineTypeConverter.dosToEntities(super.list());
    }

    @Override
    public Boolean getEntityByWorkshopId(String workshopId) {
        LambdaQueryWrapper<MachineTypeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MachineTypeDO::getWorkshopId, workshopId);
        return CollUtil.isNotEmpty(super.list(wrapper));
    }

    @Override
    public MachineTypeEntity getEntityByMachineTypeId(String machineTypeId) {
        LambdaQueryWrapper<MachineTypeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MachineTypeDO::getMachineTypeId, machineTypeId);
        return machineTypeConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public MachineTypeEntity getEntityByMachineTypeName(String machineTypeId) {
        LambdaQueryWrapper<MachineTypeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MachineTypeDO::getName, machineTypeId);
        return machineTypeConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public boolean editStatus(String machineTypeId, Integer status) {
        LambdaUpdateWrapper<MachineTypeDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(MachineTypeDO::getStatus, status);
        return commonEdit(updateWrapper, machineTypeId);
    }

    @Override
    public boolean review(String identifyingId) {
        return this.editStatus(identifyingId, ReviewStatusEnum.SUCCEED.getStatus());
    }

    @Override
    public boolean againstReview(String identifyingId) {
        return this.editStatus(identifyingId, ReviewStatusEnum.FAIL.getStatus());
    }

    private boolean commonEdit(LambdaUpdateWrapper<MachineTypeDO> updateWrapper, String machineTypeId) {
        updateWrapper.eq(MachineTypeDO::getMachineTypeId, machineTypeId);
        return super.update(new MachineTypeDO(),updateWrapper);
    }

    @Override
    public List<MachineTypeEntity> list(MachineTypeQueryEntity machineTypeQueryEntity) {
        LambdaQueryWrapper<MachineTypeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(machineTypeQueryEntity);
        return machineTypeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public MachineTypeEntity getOneById(String id) {
        LambdaQueryWrapper<MachineTypeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(MachineTypeDO::getId, id);
        return machineTypeConverter.doToEntity(super.getOne(wrapper));
    }
}
