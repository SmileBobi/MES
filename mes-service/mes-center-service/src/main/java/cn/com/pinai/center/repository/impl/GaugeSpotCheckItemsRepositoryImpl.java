package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeSpotCheckItemsDO;
import cn.com.pinai.center.bean.dataobject.GaugeUpkeepItemsDO;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.center.converter.GaugeSpotCheckItemsConverter;
import cn.com.pinai.center.converter.GaugeUpkeepItemsConverter;
import cn.com.pinai.center.mapper.GaugeSpotCheckItemsMapper;
import cn.com.pinai.center.mapper.GaugeUpkeepItemsMapper;
import cn.com.pinai.center.repository.GaugeSpotCheckItemsRepository;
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
public class GaugeSpotCheckItemsRepositoryImpl extends ServiceImpl<GaugeSpotCheckItemsMapper, GaugeSpotCheckItemsDO> implements GaugeSpotCheckItemsRepository {

    @Resource
    private GaugeUpkeepItemsConverter gaugeUpkeepItemsConverter;

    @Resource
    private GaugeSpotCheckItemsConverter gaugeSpotCheckItemsConverter;

    @Resource
    private GaugeUpkeepItemsMapper gaugeUpkeepItemsMapper;

    @Override
    public boolean del(int id) {
        LambdaQueryWrapper<GaugeSpotCheckItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeSpotCheckItemsDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean add(GaugeSpotCheckItemsEntity gaugeSpotCheckItemsEntity) {
        GaugeSpotCheckItemsDO gaugeSpotCheckItemsDO = gaugeSpotCheckItemsConverter.entityToDo(gaugeSpotCheckItemsEntity);
        return super.save(gaugeSpotCheckItemsDO);
    }

    @Override
    public PageResult<GaugeSpotCheckItemsEntity> pageQuery(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeSpotCheckItemsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeSpotCheckItemsQueryEntity);
        queryWrapper.orderByDesc(GaugeSpotCheckItemsDO::getCreateTime);
        Page<GaugeSpotCheckItemsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeSpotCheckItemsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeSpotCheckItemsEntity> list(GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsQueryEntity) {
        LambdaQueryWrapper<GaugeSpotCheckItemsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeSpotCheckItemsQueryEntity);
        queryWrapper.orderByDesc(GaugeSpotCheckItemsDO::getCreateTime);
        return gaugeSpotCheckItemsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeSpotCheckItemsEntity getEntityByContentAndType(Integer spotCheckType,String content) {
        LambdaQueryWrapper<GaugeSpotCheckItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeSpotCheckItemsDO::getSpotCheckType, spotCheckType);
        queryWrapper.eq(GaugeSpotCheckItemsDO::getContent, content);
        return gaugeSpotCheckItemsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<GaugeSpotCheckItemsEntity> listAll() {
        LambdaQueryWrapper<GaugeSpotCheckItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByDesc(GaugeSpotCheckItemsDO::getCreateTime);
        return gaugeSpotCheckItemsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeSpotCheckItemsEntity getOneById(Integer id) {
        LambdaQueryWrapper<GaugeSpotCheckItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeSpotCheckItemsDO::getId, id);
        return gaugeSpotCheckItemsConverter.doToEntity(super.getOne(queryWrapper));
    }
}