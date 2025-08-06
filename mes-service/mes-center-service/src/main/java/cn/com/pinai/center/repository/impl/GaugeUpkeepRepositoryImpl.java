package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeUpkeepDO;
import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.center.converter.GaugeUpkeepConverter;
import cn.com.pinai.center.mapper.GaugeUpkeepMapper;
import cn.com.pinai.center.repository.GaugeUpkeepRepository;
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
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-27 15:17:08
 */
@Repository
public class GaugeUpkeepRepositoryImpl extends ServiceImpl<GaugeUpkeepMapper, GaugeUpkeepDO> implements
        GaugeUpkeepRepository {

    @Resource
    private GaugeUpkeepConverter gaugeUpkeepConverter;

    @Override
    public boolean add(GaugeUpkeepEntity gaugeUpkeepEntity) {
        GaugeUpkeepDO gaugeUpkeepDO = gaugeUpkeepConverter.entityToDo(gaugeUpkeepEntity);
        return super.save(gaugeUpkeepDO);
    }

    @Override
    public boolean edit(GaugeUpkeepEntity gaugeUpkeepEntity) {
        LambdaUpdateWrapper<GaugeUpkeepDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeUpkeepDO::getGaugeCode, gaugeUpkeepEntity.getGaugeCode());
        updateWrapper.set(GaugeUpkeepDO::getEndTime, new Date());
        return super.update(new GaugeUpkeepDO(), updateWrapper);
    }

    @Override
    public PageResult<GaugeUpkeepEntity> pageQuery(GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeUpkeepDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepQueryEntity);
        Page<GaugeUpkeepDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeUpkeepConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeUpkeepEntity> list(GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity) {
        LambdaQueryWrapper<GaugeUpkeepDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepQueryEntity);
        return gaugeUpkeepConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<GaugeUpkeepEntity> listByGaugeCode(String gaugeCode) {
        LambdaQueryWrapper<GaugeUpkeepDO> queryWrapper = Wrappers.lambdaQuery(new GaugeUpkeepDO());
        queryWrapper.eq(GaugeUpkeepDO::getGaugeCode, gaugeCode);
        queryWrapper.isNull(GaugeUpkeepDO::getEndTime);
        queryWrapper.orderByDesc(GaugeUpkeepDO::getStartTime);
        return gaugeUpkeepConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean endGaugeUpkeep(Integer upkeepId) {
        LambdaUpdateWrapper<GaugeUpkeepDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeUpkeepDO::getId, upkeepId);
        updateWrapper.set(GaugeUpkeepDO::getEndTime, new Date());
        return super.update(new GaugeUpkeepDO(), updateWrapper);
    }

    @Override
    public boolean endGaugeUpkeepNew(Integer upkeepId, String upkeepContent) {
        LambdaUpdateWrapper<GaugeUpkeepDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeUpkeepDO::getId, upkeepId);
        updateWrapper.set(GaugeUpkeepDO::getEndTime, new Date());
        updateWrapper.set(GaugeUpkeepDO::getUpkeepContent, upkeepContent);
        return super.update(new GaugeUpkeepDO(), updateWrapper);
    }
}