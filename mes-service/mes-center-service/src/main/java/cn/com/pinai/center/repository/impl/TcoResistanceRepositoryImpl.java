package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoResistanceDO;
import cn.com.pinai.center.bean.entity.TcoResistanceEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceQueryEntity;
import cn.com.pinai.center.converter.TcoResistanceConverter;
import cn.com.pinai.center.mapper.TcoResistanceMapper;
import cn.com.pinai.center.repository.TcoResistanceRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 * @description TCO电测阻值规则repository接口实现类
 * @date 2024/11/04
 * author ljz
 */
@Repository
public class TcoResistanceRepositoryImpl extends ServiceImpl<TcoResistanceMapper, TcoResistanceDO> implements TcoResistanceRepository {
    @Resource
    private TcoResistanceConverter converter;

    @Override
    public boolean add(TcoResistanceEntity entity) {
        TcoResistanceDO entityToDo = converter.entityToDo(entity);
        return save(entityToDo);
    }

    @Override
    public boolean edit(TcoResistanceEntity entity) {
        LambdaUpdateWrapper<TcoResistanceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoResistanceDO::getMachineTypeName, entity.getMachineTypeName());
        updateWrapper.set(TcoResistanceDO::getResistanceUpperLimit, entity.getResistanceUpperLimit());
        updateWrapper.set(TcoResistanceDO::getResistanceLowerLimit, entity.getResistanceLowerLimit());
        return super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        return removeById(id);
    }

    @Override
    public PageResult<TcoResistanceEntity> pageQuery(TcoResistanceQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoResistanceDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        Page<TcoResistanceDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TcoResistanceDO> pageResult = page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public TcoResistanceEntity getByMachineTypeId(String machineTypeId) {
        LambdaQueryWrapper<TcoResistanceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoResistanceDO::getMachineTypeId, machineTypeId);
        return converter.doToEntity(getOne(queryWrapper));
    }

    @Override
    public TcoResistanceEntity getByMachineTypeName(String machineTypeName) {
        LambdaQueryWrapper<TcoResistanceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoResistanceDO::getMachineTypeName, machineTypeName);
        return converter.doToEntity(getOne(queryWrapper));
    }

    @Override
    public TcoResistanceEntity getByMachineTypeNameAndStatus(String machineTypeName, Integer status) {
        LambdaQueryWrapper<TcoResistanceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoResistanceDO::getMachineTypeName, machineTypeName);
        queryWrapper.eq(TcoResistanceDO::getStatus, status);
        return converter.doToEntity(getOne(queryWrapper));
    }

    @Override
    public boolean updateStatus(String machineTypeName, Integer status) {
        LambdaUpdateWrapper<TcoResistanceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoResistanceDO::getMachineTypeName, machineTypeName);
        updateWrapper.set(TcoResistanceDO::getStatus, status);
        return update(updateWrapper);
    }
}
