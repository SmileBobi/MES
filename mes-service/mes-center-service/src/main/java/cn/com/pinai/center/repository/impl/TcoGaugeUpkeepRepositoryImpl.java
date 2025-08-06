package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoGaugeUpkeepDO;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepQueryEntity;
import cn.com.pinai.center.converter.TcoGaugeUpkeepConverter;
import cn.com.pinai.center.mapper.TcoGaugeUpkeepMapper;
import cn.com.pinai.center.repository.TcoGaugeUpkeepRepository;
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
public class TcoGaugeUpkeepRepositoryImpl extends ServiceImpl<TcoGaugeUpkeepMapper, TcoGaugeUpkeepDO> implements
        TcoGaugeUpkeepRepository {

    @Resource
    private TcoGaugeUpkeepConverter tcoGaugeUpkeepConverter;

    @Override
    public boolean add(TcoGaugeUpkeepEntity gaugeUpkeepEntity) {
        TcoGaugeUpkeepDO gaugeUpkeepDO = tcoGaugeUpkeepConverter.entityToDo(gaugeUpkeepEntity);
        return super.save(gaugeUpkeepDO);
    }

    @Override
    public boolean edit(TcoGaugeUpkeepEntity gaugeUpkeepEntity) {
        LambdaUpdateWrapper<TcoGaugeUpkeepDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoGaugeUpkeepDO::getGaugeCode, gaugeUpkeepEntity.getGaugeCode());
        updateWrapper.set(TcoGaugeUpkeepDO::getEndTime, new Date());
        return super.update(new TcoGaugeUpkeepDO(), updateWrapper);
    }

    @Override
    public PageResult<TcoGaugeUpkeepEntity> pageQuery(TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoGaugeUpkeepDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepQueryEntity);
        Page<TcoGaugeUpkeepDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return tcoGaugeUpkeepConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<TcoGaugeUpkeepEntity> list(TcoGaugeUpkeepQueryEntity gaugeUpkeepQueryEntity) {
        LambdaQueryWrapper<TcoGaugeUpkeepDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepQueryEntity);
        return tcoGaugeUpkeepConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<TcoGaugeUpkeepEntity> listByGaugeCode(String gaugeCode) {
        LambdaQueryWrapper<TcoGaugeUpkeepDO> queryWrapper = Wrappers.lambdaQuery(new TcoGaugeUpkeepDO());
        queryWrapper.eq(TcoGaugeUpkeepDO::getGaugeCode, gaugeCode);
        queryWrapper.isNull(TcoGaugeUpkeepDO::getEndTime);
        queryWrapper.orderByDesc(TcoGaugeUpkeepDO::getStartTime);
        return tcoGaugeUpkeepConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean endGaugeUpkeep(Integer upkeepId) {
        LambdaUpdateWrapper<TcoGaugeUpkeepDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoGaugeUpkeepDO::getId, upkeepId);
        updateWrapper.set(TcoGaugeUpkeepDO::getEndTime, new Date());
        return super.update(new TcoGaugeUpkeepDO(), updateWrapper);
    }
}