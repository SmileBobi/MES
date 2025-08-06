package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PullTestDataDO;
import cn.com.pinai.center.bean.entity.PullTestDataEntity;
import cn.com.pinai.center.bean.entity.PullTestDataQueryEntity;
import cn.com.pinai.center.converter.PullTestDataConverter;
import cn.com.pinai.center.mapper.PullTestDataMapper;
import cn.com.pinai.center.repository.PullTestDataRepository;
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
public class PullTestDataRepositoryImpl extends ServiceImpl<PullTestDataMapper, PullTestDataDO> implements PullTestDataRepository {

    @Resource
    private PullTestDataConverter pullTestDataConverter;

    @Resource
    private PullTestDataMapper pullTestDataMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(PullTestDataEntity pullTestDataEntity) {
        PullTestDataDO pullTestDataDO = pullTestDataConverter.entityToDo(pullTestDataEntity);
        return super.save(pullTestDataDO);
    }

    @Override
    public boolean addBatch(List<PullTestDataEntity> entityList) {
        return super.saveBatch(pullTestDataConverter.entitiesToDos(entityList));
    }

    @Override
    public PageResult<PullTestDataEntity> pageQuery(PullTestDataQueryEntity pullTestDataQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PullTestDataDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(pullTestDataQueryEntity);
        queryWrapper.orderByDesc(PullTestDataDO::getCreateTime);
        Page<PullTestDataDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<PullTestDataDO> pageResult = super.page(page, queryWrapper);
        return pullTestDataConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public PullTestDataEntity getOneById(Long id) {
        LambdaQueryWrapper<PullTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullTestDataDO::getId, id);
        return pullTestDataConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<PullTestDataEntity> getListByCreateTime(Date createTime) {
        LambdaQueryWrapper<PullTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullTestDataDO::getCreateTime, createTime);
        return pullTestDataConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<PullTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullTestDataDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(PullTestDataEntity pullTestDataEntity) {
        LambdaUpdateWrapper<PullTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PullTestDataDO::getId, pullTestDataEntity.getId());
        updateWrapper.set(PullTestDataDO::getTestValue, pullTestDataEntity.getTestValue());
        updateWrapper.set(PullTestDataDO::getUpdateTime, new Date());
        updateWrapper.set(PullTestDataDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new PullTestDataDO(), updateWrapper);
    }

    @Override
    public boolean editByCreateTime(Date createTime, Double max, Double min, Double sum, Double avg, Double r) {
        LambdaUpdateWrapper<PullTestDataDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PullTestDataDO::getCreateTime, createTime);
        updateWrapper.set(PullTestDataDO::getMaxValue, max);
        updateWrapper.set(PullTestDataDO::getMinValue, min);
        updateWrapper.set(PullTestDataDO::getSumValue, sum);
        updateWrapper.set(PullTestDataDO::getAverageValue, avg);
        updateWrapper.set(PullTestDataDO::getRValue, r);
        updateWrapper.set(PullTestDataDO::getUpdateTime, new Date());
        updateWrapper.set(PullTestDataDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(updateWrapper);
    }

    @Override
    public List<PullTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standardName) {
        List<Date> todayExtremeTime = DateHelper.getTodayExtremeTime();
        LambdaQueryWrapper<PullTestDataDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PullTestDataDO::getMaterialCode, materialCode);
        queryWrapper.eq(PullTestDataDO::getProduceCode, produceCode);
        queryWrapper.eq(PullTestDataDO::getStandardName, standardName);
        queryWrapper.between(PullTestDataDO::getCreateTime, todayExtremeTime.get(0), todayExtremeTime.get(1));
        queryWrapper.groupBy(PullTestDataDO::getCreateTime);
        queryWrapper.select(PullTestDataDO::getCreateTime);
        return pullTestDataConverter.dosToEntities(super.list(queryWrapper));
    }
}
