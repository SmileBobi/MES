package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.entity.EquipmentOperationEntity;
import cn.com.pinai.center.bean.entity.EquipmentOperationQueryEntity;
import cn.com.pinai.center.enums.EquipmentBindStatusEnum;
import cn.com.pinai.center.repository.EquipmentOperationRepository;
import cn.com.pinai.center.bean.dataobject.EquipmentOperationDO;
import cn.com.pinai.center.mapper.EquipmentOperationMapper;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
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
import java.util.Queue;

import cn.com.pinai.center.converter.EquipmentOperationConverter;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author
 * @since 2022-01-11 20:06:35
 */
@Repository
public class EquipmentOperationRepositoryImpl extends ServiceImpl<EquipmentOperationMapper, EquipmentOperationDO> implements EquipmentOperationRepository {

    @Resource
    private EquipmentOperationConverter equipmentOperationConverter;


    @Override
    public boolean add(EquipmentOperationEntity equipmentOperationEntity) {
        EquipmentOperationDO equipmentOperationDO = equipmentOperationConverter.entityToDo(equipmentOperationEntity);
        return super.save(equipmentOperationDO);
    }

    @Override
    public boolean edit(EquipmentOperationEntity equipmentOperationEntity) {
        LambdaUpdateWrapper<EquipmentOperationDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(updateWrapper);
    }

    @Override
    public boolean getEntityByEquipmentId(String equipmentId) {
        LambdaQueryWrapper<EquipmentOperationDO> queryWrapper = Wrappers.lambdaQuery(EquipmentOperationDO.class);
        queryWrapper.eq(EquipmentOperationDO::getStatus, EquipmentBindStatusEnum.YES.getStatus());
        queryWrapper.eq(EquipmentOperationDO::getEquipmentId, equipmentId);
        return CollUtil.isNotEmpty(super.list(queryWrapper));
    }

    @Override
    public EquipmentOperationEntity getEquipmentOperationByUserId(String userId) {
        LambdaQueryWrapper<EquipmentOperationDO> queryWrapper = Wrappers.lambdaQuery(EquipmentOperationDO.class);
        queryWrapper.eq(EquipmentOperationDO::getStatus, EquipmentBindStatusEnum.YES.getStatus());
        queryWrapper.eq(EquipmentOperationDO::getCreateUserId, userId);
        return equipmentOperationConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public PageResult<EquipmentOperationEntity> pageQuery(EquipmentOperationQueryEntity equipmentOperationQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<EquipmentOperationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(equipmentOperationQueryEntity);
        Page<EquipmentOperationDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return equipmentOperationConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<EquipmentOperationEntity> list(EquipmentOperationQueryEntity equipmentOperationQueryEntity) {
        LambdaQueryWrapper<EquipmentOperationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(equipmentOperationQueryEntity);
        return equipmentOperationConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean equipmentUnbind(String operationId) {
        LambdaUpdateWrapper<EquipmentOperationDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(EquipmentOperationDO::getOperationId, operationId);
        updateWrapper.set(EquipmentOperationDO::getStatus, EquipmentBindStatusEnum.NO.getStatus());
        updateWrapper.set(EquipmentOperationDO::getUpdateUserId, TokenHelper.getUserId());
        updateWrapper.set(EquipmentOperationDO::getUpdateUser, TokenHelper.getUsername());
        return super.update(updateWrapper);
    }
}