package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ShutdownCleanMaterialEquipmentDO;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentQueryEntity;
import cn.com.pinai.center.converter.ShutdownCleanMaterialEquipmentConverter;
import cn.com.pinai.center.mapper.ShutdownCleanMaterialEquipmentMapper;
import cn.com.pinai.center.repository.ShutdownCleanMaterialEquipmentRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class ShutdownCleanMaterialEquipmentRepositoryImpl extends ServiceImpl<ShutdownCleanMaterialEquipmentMapper, ShutdownCleanMaterialEquipmentDO> implements ShutdownCleanMaterialEquipmentRepository {
    @Resource
    private ShutdownCleanMaterialEquipmentConverter ShutdownCleanMaterialEquipmentConverter;

    @Override
    public void add(ShutdownCleanMaterialEquipmentEntity shutdownCleanMaterialEquipmentEntity) {
        super.save(ShutdownCleanMaterialEquipmentConverter.entityToDo(shutdownCleanMaterialEquipmentEntity));
    }

    @Override
    public void edit(ShutdownCleanMaterialEquipmentEntity entity) {
        LambdaUpdateWrapper<ShutdownCleanMaterialEquipmentDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ShutdownCleanMaterialEquipmentDO::getEquipmentId, entity.getEquipmentId());
        updateWrapper.set(ShutdownCleanMaterialEquipmentDO::getStatus, entity.getStatus());
        updateWrapper.set(ShutdownCleanMaterialEquipmentDO::getStartTime, entity.getStartTime());
        updateWrapper.set(ShutdownCleanMaterialEquipmentDO::getEndTime, entity.getEndTime());
        updateWrapper.set(ShutdownCleanMaterialEquipmentDO::getUpdateTime, new Date());
        super.update(updateWrapper);
    }

    @Override
    public PageResult<ShutdownCleanMaterialEquipmentEntity> pageQuery(ShutdownCleanMaterialEquipmentQueryEntity shutdownCleanMaterialEquipmentQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ShutdownCleanMaterialEquipmentDO> wrapper = MybatisQueryHelper.buildQueryWrapper(shutdownCleanMaterialEquipmentQueryEntity);
        wrapper.orderByDesc(ShutdownCleanMaterialEquipmentDO::getCreateTime);
        Page<ShutdownCleanMaterialEquipmentDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return ShutdownCleanMaterialEquipmentConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public ShutdownCleanMaterialEquipmentEntity getOneByEquipmentId(String equipmentId) {
        LambdaQueryWrapper<ShutdownCleanMaterialEquipmentDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShutdownCleanMaterialEquipmentDO::getEquipmentId, equipmentId);
        return ShutdownCleanMaterialEquipmentConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ShutdownCleanMaterialEquipmentEntity> allShutdownEquipment() {
        LambdaQueryWrapper<ShutdownCleanMaterialEquipmentDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShutdownCleanMaterialEquipmentDO::getStatus, YesOrNotEnum.YES.getStatus());
        return ShutdownCleanMaterialEquipmentConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateStatusByEquipmentId(String equipmentId, String status) {
        LambdaUpdateWrapper<ShutdownCleanMaterialEquipmentDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ShutdownCleanMaterialEquipmentDO::getEquipmentId, equipmentId);
        updateWrapper.set(ShutdownCleanMaterialEquipmentDO::getStatus, status);
        updateWrapper.set(ShutdownCleanMaterialEquipmentDO::getUpdateTime, new Date());
        return super.update(updateWrapper);
    }
}
