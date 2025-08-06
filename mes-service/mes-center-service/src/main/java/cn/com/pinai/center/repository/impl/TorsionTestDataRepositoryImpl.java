package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.TorsionTestDataAddReq;
import cn.com.pinai.center.bean.dataobject.TorsionTestDataDO;
import cn.com.pinai.center.bean.entity.TorsionTestDataEntity;
import cn.com.pinai.center.bean.entity.TorsionTestDataQueryEntity;
import cn.com.pinai.center.converter.TorsionTestDataConverter;
import cn.com.pinai.center.mapper.TorsionTestDataMapper;
import cn.com.pinai.center.repository.TorsionTestDataRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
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

/**
 * @author ljz
 */
@Repository
public class TorsionTestDataRepositoryImpl extends ServiceImpl<TorsionTestDataMapper, TorsionTestDataDO> implements TorsionTestDataRepository {

    @Resource
    private TorsionTestDataConverter torsionTestDataConverter;

    @Resource
    private TorsionTestDataMapper torsionTestDataMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(TorsionTestDataEntity torsionTestDataEntity) {
        TorsionTestDataDO torsionTestDataDO = torsionTestDataConverter.entityToDo(torsionTestDataEntity);
        return super.save(torsionTestDataDO);
    }

    @Override
    public boolean addBatch(List<TorsionTestDataEntity> entityList) {
        return super.saveBatch(torsionTestDataConverter.entitiesToDos(entityList));
    }

    @Override
    public PageResult<TorsionTestDataEntity> pageQuery(TorsionTestDataQueryEntity torsionTestDataQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TorsionTestDataDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(torsionTestDataQueryEntity);
        queryWrapper.orderByDesc(TorsionTestDataDO::getCreateTime);
        Page<TorsionTestDataDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TorsionTestDataDO> pageResult = super.page(page, queryWrapper);
        return torsionTestDataConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public TorsionTestDataEntity getOneById(Long id) {
        LambdaQueryWrapper<TorsionTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionTestDataDO::getId, id);
        return torsionTestDataConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<TorsionTestDataEntity> getListByCreateTime(Date createTime) {
        LambdaQueryWrapper<TorsionTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionTestDataDO::getCreateTime, createTime);
        return torsionTestDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<TorsionTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TorsionTestDataDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(TorsionTestDataEntity torsionTestDataEntity) {
        LambdaUpdateWrapper<TorsionTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TorsionTestDataDO::getId, torsionTestDataEntity.getId());
        updateWrapper.set(TorsionTestDataDO::getTestValue, torsionTestDataEntity.getTestValue());
        updateWrapper.set(TorsionTestDataDO::getUpdateTime, new Date());
        updateWrapper.set(TorsionTestDataDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new TorsionTestDataDO(), updateWrapper);
    }

    @Override
    public boolean editByCreateTime(Date createTime, Double max, Double min, Double sum, Double avg, Double r) {
        LambdaUpdateWrapper<TorsionTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TorsionTestDataDO::getCreateTime, createTime);
        updateWrapper.set(TorsionTestDataDO::getMaxValue, max);
        updateWrapper.set(TorsionTestDataDO::getMinValue, min);
        updateWrapper.set(TorsionTestDataDO::getSumValue, sum);
        updateWrapper.set(TorsionTestDataDO::getAverageValue, avg);
        updateWrapper.set(TorsionTestDataDO::getRValue, r);
        updateWrapper.set(TorsionTestDataDO::getUpdateTime, new Date());
        updateWrapper.set(TorsionTestDataDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(updateWrapper);
    }

    @Override
    public Boolean checkRepeatData(String classes, List<Date> dateInterval, TorsionTestDataAddReq req) {
        LambdaUpdateWrapper<TorsionTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TorsionTestDataDO::getMaterialCode, req.getMaterialCode());
        updateWrapper.eq(TorsionTestDataDO::getProduceCode, req.getProduceCode());
        updateWrapper.eq(TorsionTestDataDO::getStandard, req.getStandard());
        updateWrapper.eq(TorsionTestDataDO::getClasses, classes);
        updateWrapper.between(TorsionTestDataDO::getCreateTime, dateInterval.get(0), dateInterval.get(1));
        return super.count(updateWrapper) > 0;
    }
}
