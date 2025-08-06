package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.SizeTestDataDO;
import cn.com.pinai.center.bean.entity.SizeTestDataEntity;
import cn.com.pinai.center.bean.entity.SizeTestDataQueryEntity;
import cn.com.pinai.center.converter.SizeTestDataConverter;
import cn.com.pinai.center.mapper.SizeTestDataMapper;
import cn.com.pinai.center.repository.SizeTestDataRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.DateHelper;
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
public class SizeTestDataRepositoryImpl extends ServiceImpl<SizeTestDataMapper, SizeTestDataDO> implements SizeTestDataRepository {

    @Resource
    private SizeTestDataConverter sizeTestDataConverter;

    @Resource
    private SizeTestDataMapper sizeTestDataMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(SizeTestDataEntity sizeTestDataEntity) {
        SizeTestDataDO sizeTestDataDO = sizeTestDataConverter.entityToDo(sizeTestDataEntity);
        return super.save(sizeTestDataDO);
    }

    @Override
    public boolean addBatch(List<SizeTestDataEntity> entityList) {
        return super.saveBatch(sizeTestDataConverter.entitiesToDos(entityList));
    }

    @Override
    public PageResult<SizeTestDataEntity> pageQuery(SizeTestDataQueryEntity sizeTestDataQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<SizeTestDataDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(sizeTestDataQueryEntity);
        queryWrapper.orderByDesc(SizeTestDataDO::getCreateTime);
        Page<SizeTestDataDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<SizeTestDataDO> pageResult = super.page(page, queryWrapper);
        return sizeTestDataConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public SizeTestDataEntity getOneById(Long id) {
        LambdaQueryWrapper<SizeTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeTestDataDO::getId, id);
        return sizeTestDataConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<SizeTestDataEntity> getListByCreateTime(Date createTime) {
        LambdaQueryWrapper<SizeTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeTestDataDO::getCreateTime, createTime);
        return sizeTestDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<SizeTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeTestDataDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(SizeTestDataEntity sizeTestDataEntity) {
        LambdaUpdateWrapper<SizeTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(SizeTestDataDO::getId, sizeTestDataEntity.getId());
        updateWrapper.set(SizeTestDataDO::getTestValue, sizeTestDataEntity.getTestValue());
        updateWrapper.set(SizeTestDataDO::getUpdateTime, new Date());
        updateWrapper.set(SizeTestDataDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new SizeTestDataDO(), updateWrapper);
    }

    @Override
    public boolean editByCreateTime(Date createTime, Double max, Double min, Double sum, Double avg, Double r) {
        LambdaUpdateWrapper<SizeTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(SizeTestDataDO::getCreateTime, createTime);
        updateWrapper.set(SizeTestDataDO::getMaxValue, max);
        updateWrapper.set(SizeTestDataDO::getMinValue, min);
        updateWrapper.set(SizeTestDataDO::getSumValue, sum);
        updateWrapper.set(SizeTestDataDO::getAverageValue, avg);
        updateWrapper.set(SizeTestDataDO::getRValue, r);
        updateWrapper.set(SizeTestDataDO::getUpdateTime, new Date());
        updateWrapper.set(SizeTestDataDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(updateWrapper);
    }

    @Override
    public List<SizeTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standard) {
        List<Date> todayExtremeTime = DateHelper.getTodayExtremeTime();
        LambdaQueryWrapper<SizeTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(SizeTestDataDO::getMaterialCode, materialCode);
        queryWrapper.eq(SizeTestDataDO::getProduceCode, produceCode);
        queryWrapper.eq(SizeTestDataDO::getStandard, standard);
        queryWrapper.between(SizeTestDataDO::getCreateTime, todayExtremeTime.get(0), todayExtremeTime.get(1));
        queryWrapper.groupBy(SizeTestDataDO::getCreateTime);
        queryWrapper.select(SizeTestDataDO::getCreateTime);
        return sizeTestDataConverter.dosToEntities(super.list(queryWrapper));
    }

}
