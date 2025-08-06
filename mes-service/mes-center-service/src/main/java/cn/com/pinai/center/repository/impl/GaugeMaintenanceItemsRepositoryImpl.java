package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeMaintenanceItemsDO;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsQueryEntity;
import cn.com.pinai.center.converter.GaugeMaintenanceItemsConverter;
import cn.com.pinai.center.mapper.GaugeMaintenanceItemsMapper;
import cn.com.pinai.center.repository.GaugeMaintenanceItemsRepository;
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
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Repository
public class GaugeMaintenanceItemsRepositoryImpl extends ServiceImpl<GaugeMaintenanceItemsMapper, GaugeMaintenanceItemsDO> implements GaugeMaintenanceItemsRepository {

    @Resource
    private GaugeMaintenanceItemsConverter gaugeMaintenanceItemsConverter;

    @Resource
    private GaugeMaintenanceItemsMapper gaugeMaintenanceItemsMapper;

    @Override
    public boolean del(int id) {
        LambdaQueryWrapper<GaugeMaintenanceItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeMaintenanceItemsDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean add(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity) {
        GaugeMaintenanceItemsDO GaugeMaintenanceItemsDO = gaugeMaintenanceItemsConverter.entityToDo(gaugeMaintenanceItemsEntity);
        return super.save(GaugeMaintenanceItemsDO);
    }

    @Override
    public boolean edit(GaugeMaintenanceItemsEntity gaugeMaintenanceItemsEntity) {
        LambdaUpdateWrapper<GaugeMaintenanceItemsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeMaintenanceItemsDO::getContent, gaugeMaintenanceItemsEntity.getContent());
        return super.update(new GaugeMaintenanceItemsDO(), updateWrapper);
    }

    @Override
    public PageResult<GaugeMaintenanceItemsEntity> pageQuery(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeMaintenanceItemsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeMaintenanceItemsQueryEntity);
        queryWrapper.orderByDesc(GaugeMaintenanceItemsDO::getCreateTime);
        Page<GaugeMaintenanceItemsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeMaintenanceItemsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeMaintenanceItemsEntity> list(GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsQueryEntity) {
        LambdaQueryWrapper<GaugeMaintenanceItemsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeMaintenanceItemsQueryEntity);
        queryWrapper.orderByDesc(GaugeMaintenanceItemsDO::getCreateTime);
        return gaugeMaintenanceItemsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeMaintenanceItemsEntity getEntityByContent(String content) {
        LambdaQueryWrapper<GaugeMaintenanceItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeMaintenanceItemsDO::getContent, content);
        return gaugeMaintenanceItemsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<GaugeMaintenanceItemsEntity> listAll() {
        LambdaQueryWrapper<GaugeMaintenanceItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByDesc(GaugeMaintenanceItemsDO::getCreateTime);
        return gaugeMaintenanceItemsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public GaugeMaintenanceItemsEntity getOneById(Integer id) {
        LambdaQueryWrapper<GaugeMaintenanceItemsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeMaintenanceItemsDO::getId, id);
        return gaugeMaintenanceItemsConverter.doToEntity(super.getOne(queryWrapper));
    }
}