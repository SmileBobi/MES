package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeUpkeepItemsDO;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.center.converter.GaugeUpkeepItemsConverter;
import cn.com.pinai.center.mapper.GaugeUpkeepItemsMapper;
import cn.com.pinai.center.repository.GaugeUpkeepItemsRepository;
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
import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@Repository
public class GaugeUpkeepItemsRepositoryImpl extends ServiceImpl<GaugeUpkeepItemsMapper, GaugeUpkeepItemsDO> implements GaugeUpkeepItemsRepository {

    @Resource
    private GaugeUpkeepItemsConverter gaugeUpkeepItemsConverter;

    @Resource
    private GaugeUpkeepItemsMapper gaugeUpkeepItemsMapper;

    @Override
    public boolean del(int id) {
        LambdaQueryWrapper<GaugeUpkeepItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeUpkeepItemsDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean add(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity) {
        GaugeUpkeepItemsDO gaugeUpkeepItemsDO = gaugeUpkeepItemsConverter.entityToDo(gaugeUpkeepItemsEntity);
        return super.save(gaugeUpkeepItemsDO);
    }

    @Override
    public boolean edit(GaugeUpkeepItemsEntity gaugeUpkeepItemsEntity) {
        LambdaUpdateWrapper<GaugeUpkeepItemsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeUpkeepItemsDO::getContent, gaugeUpkeepItemsEntity.getContent());
        return super.update(new GaugeUpkeepItemsDO(), updateWrapper);
    }

    @Override
    public PageResult<GaugeUpkeepItemsEntity> pageQuery(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeUpkeepItemsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepItemsQueryEntity);
        queryWrapper.orderByDesc(GaugeUpkeepItemsDO::getCreateTime);
        Page<GaugeUpkeepItemsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeUpkeepItemsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeUpkeepItemsEntity> list(GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsQueryEntity) {
        LambdaQueryWrapper<GaugeUpkeepItemsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepItemsQueryEntity);
        queryWrapper.orderByDesc(GaugeUpkeepItemsDO::getCreateTime);
        return gaugeUpkeepItemsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeUpkeepItemsEntity getEntityByContent(String content) {
        LambdaQueryWrapper<GaugeUpkeepItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeUpkeepItemsDO::getContent, content);
        return gaugeUpkeepItemsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<GaugeUpkeepItemsEntity> listAll() {
        LambdaQueryWrapper<GaugeUpkeepItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByDesc(GaugeUpkeepItemsDO::getCreateTime);
        return gaugeUpkeepItemsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeUpkeepItemsEntity getOneById(Integer id) {
        LambdaQueryWrapper<GaugeUpkeepItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeUpkeepItemsDO::getId, id);
        return gaugeUpkeepItemsConverter.doToEntity(super.getOne(queryWrapper));
    }
}