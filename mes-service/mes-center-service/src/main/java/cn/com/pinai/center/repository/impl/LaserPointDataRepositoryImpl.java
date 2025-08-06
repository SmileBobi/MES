package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.LaserPointDataDO;
import cn.com.pinai.center.bean.entity.LaserPointDataEntity;
import cn.com.pinai.center.converter.LaserPointDataConverter;
import cn.com.pinai.center.mapper.LaserPointDataMapper;
import cn.com.pinai.center.repository.LaserPointDataRepository;
import cn.com.pinai.core.constant.YesOrNotEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * 激光焊接点位信息数据操作层
 */
@Repository
public class LaserPointDataRepositoryImpl extends ServiceImpl<LaserPointDataMapper, LaserPointDataDO> implements LaserPointDataRepository {

    @Resource
    private LaserPointDataConverter pointDataConverter;

    @Resource
    private LaserPointDataMapper pointDataMapper;

    @Override
    public boolean add(LaserPointDataEntity pointDataEntity) {
        LaserPointDataDO pointDataDO = pointDataConverter.entityToDo(pointDataEntity);
        return super.save(pointDataDO);
    }

    @Override
    public boolean edit(LaserPointDataEntity entity) {
        LambdaUpdateWrapper<LaserPointDataDO> updateWrapper = Wrappers.lambdaUpdate(LaserPointDataDO.class);
        updateWrapper.set(LaserPointDataDO::getExtraInfo, entity.getExtraInfo());
        updateWrapper.eq(LaserPointDataDO::getId, entity.getId());
        return super.update(updateWrapper);
    }

    @Override
    public List<LaserPointDataEntity> getLaserListByGaugeCodeAndMaterialProductionCode(String abrasivesCode, List<String> productionCodes) {
        LambdaQueryWrapper<LaserPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(LaserPointDataDO::getGaugeCode, abrasivesCode);
        queryWrapper.in(LaserPointDataDO::getMaterialProductionCode, productionCodes);
        return pointDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean addBatch(List<LaserPointDataEntity> pointDataEntityList) {
        List<LaserPointDataDO> laserPointDataDOS = pointDataConverter.entitiesToDos(pointDataEntityList);
        return super.saveBatch(laserPointDataDOS);
    }

    @Override
    public LaserPointDataEntity getByCodeAndPointId(String materialProductionCode, Integer serialNum) {
        LambdaQueryWrapper<LaserPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(LaserPointDataDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(LaserPointDataDO::getPointId, serialNum);
        return pointDataConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<LaserPointDataEntity> getPointsByCode(String materialProductionCode, List<Integer> points) {
        LambdaQueryWrapper<LaserPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(LaserPointDataDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.in(LaserPointDataDO::getPointId, points);
        return pointDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<LaserPointDataEntity> getPointsByTagAndCode(String materialProductionCode, String tag) {
        LambdaQueryWrapper<LaserPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(LaserPointDataDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.in(LaserPointDataDO::getTag, tag);
        return pointDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Integer countByCode(String materialProductionCode) {
        LambdaQueryWrapper<LaserPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(LaserPointDataDO::getMaterialProductionCode, materialProductionCode);
        return Math.toIntExact(super.count(queryWrapper));
    }

    @Override
    public LaserPointDataEntity getByMaterialProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<LaserPointDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(LaserPointDataDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(LaserPointDataDO::getFirstReport, YesOrNotEnum.YES.getStatus());
        return pointDataConverter.doToEntity(super.getOne(queryWrapper));
    }
}