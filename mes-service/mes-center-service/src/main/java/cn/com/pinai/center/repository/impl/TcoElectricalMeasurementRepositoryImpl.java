package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoElectricalMeasurementDO;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementEntity;
import cn.com.pinai.center.bean.entity.TcoElectricalMeasurementQueryEntity;
import cn.com.pinai.center.converter.TcoElectricalMeasurementConverter;
import cn.com.pinai.center.mapper.TcoElectricalMeasurementMapper;
import cn.com.pinai.center.repository.TcoElectricalMeasurementRepository;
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
import java.util.List;

/**
 * @description TCO电测数据repository接口实现类
 * @date 2024/11/05
 * author ljz
 */
@Repository
public class TcoElectricalMeasurementRepositoryImpl extends ServiceImpl<TcoElectricalMeasurementMapper, TcoElectricalMeasurementDO> implements TcoElectricalMeasurementRepository {
    @Resource
    private TcoElectricalMeasurementConverter converter;

    @Override
    public boolean add(TcoElectricalMeasurementEntity entity) {
        TcoElectricalMeasurementDO entityToDo = converter.entityToDo(entity);
        return save(entityToDo);
    }

    @Override
    public boolean addBatch(List<TcoElectricalMeasurementEntity> list) {
        List<TcoElectricalMeasurementDO> entityList = converter.entitiesToDos(list);
        return saveBatch(entityList);
    }

    @Override
    public boolean delete(String id) {
        return removeById(id);
    }

    @Override
    public PageResult<TcoElectricalMeasurementEntity> pageQuery(TcoElectricalMeasurementQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoElectricalMeasurementDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(TcoElectricalMeasurementDO::getCreateTime);
        Page<TcoElectricalMeasurementDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TcoElectricalMeasurementDO> pageResult = page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<TcoElectricalMeasurementEntity> listNgData() {
        LambdaQueryWrapper<TcoElectricalMeasurementDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoElectricalMeasurementDO::getResult, Integer.valueOf(YesOrNotEnum.NOT.getStatus()));
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateById(TcoElectricalMeasurementEntity entity) {
        LambdaUpdateWrapper<TcoElectricalMeasurementDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoElectricalMeasurementDO::getId, entity.getId());
        updateWrapper.set(TcoElectricalMeasurementDO::getResistanceValue, entity.getResistanceValue());
        updateWrapper.set(TcoElectricalMeasurementDO::getResult, YesOrNotEnum.YES.getStatus());
        return super.update(updateWrapper);
    }
}
