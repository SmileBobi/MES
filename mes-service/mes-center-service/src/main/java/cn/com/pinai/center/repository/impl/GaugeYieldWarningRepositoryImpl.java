package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeYieldWarningDO;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.center.converter.GaugeYieldWarningConverter;
import cn.com.pinai.center.mapper.GaugeYieldWarningMapper;
import cn.com.pinai.center.repository.GaugeYieldWarningRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 冶具备良率预警 数据操作层
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Repository
public class GaugeYieldWarningRepositoryImpl extends ServiceImpl<GaugeYieldWarningMapper, GaugeYieldWarningDO> implements
        GaugeYieldWarningRepository {

    @Resource
    private GaugeYieldWarningConverter gaugeYieldWarningConverter;

    @Override
    public boolean add(GaugeYieldWarningEntity GaugeYieldWarningEntity) {
        GaugeYieldWarningDO gaugeYieldWarningDO = gaugeYieldWarningConverter.entityToDo
                (GaugeYieldWarningEntity);
        return super.save(gaugeYieldWarningDO);
    }

    @Override
    public PageResult<GaugeYieldWarningEntity> pageQuery(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity,
                                                             PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeYieldWarningQueryEntity);
        queryWrapper.orderByDesc(GaugeYieldWarningDO::getWarningTime);
        Page<GaugeYieldWarningDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeYieldWarningConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public Long count(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity) {
        LambdaQueryWrapper<GaugeYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeYieldWarningQueryEntity);
        return super.count(queryWrapper);
    }

    @Override
    public List<GaugeYieldWarningEntity> list(GaugeYieldWarningQueryEntity gaugeYieldWarningQueryEntity) {
        LambdaQueryWrapper<GaugeYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeYieldWarningQueryEntity);
        return gaugeYieldWarningConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeYieldWarningEntity getLast(String gaugeCode) {
        LambdaQueryWrapper<GaugeYieldWarningDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeYieldWarningDO::getGaugeCode, gaugeCode);
        queryWrapper.orderByDesc(GaugeYieldWarningDO::getId);
        queryWrapper.last("limit 1");
        return gaugeYieldWarningConverter.doToEntity(super.getOne(queryWrapper));
    }
}