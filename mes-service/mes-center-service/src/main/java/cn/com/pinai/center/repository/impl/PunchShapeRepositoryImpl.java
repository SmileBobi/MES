package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PunchShapeDO;
import cn.com.pinai.center.bean.entity.PunchShapeEntity;
import cn.com.pinai.center.bean.entity.PunchShapeQueryEntity;
import cn.com.pinai.center.converter.PunchShapeConverter;
import cn.com.pinai.center.mapper.PunchShapeMapper;
import cn.com.pinai.center.repository.PunchShapeRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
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
public class PunchShapeRepositoryImpl extends ServiceImpl<PunchShapeMapper, PunchShapeDO> implements PunchShapeRepository {

    @Resource
    private PunchShapeConverter converter;

    @Resource
    private PunchShapeMapper mapper;

    @Override
    public boolean add(PunchShapeEntity entity) {
        PunchShapeDO punchShapeDO = converter.entityToDo(entity);
        return super.save(punchShapeDO);
    }

    @Override
    public boolean addBatch(List<PunchShapeEntity> list) {
        List<PunchShapeDO> dolist = converter.entitiesToDos(list);
        return super.saveBatch(dolist);
    }

    @Override
    public PageResult<PunchShapeEntity> pageQuery(PunchShapeQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PunchShapeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(PunchShapeDO::getCreateTime);
        Page<PunchShapeDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<PunchShapeDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<PunchShapeEntity> listQuery(PunchShapeQueryEntity queryEntity) {
        LambdaQueryWrapper<PunchShapeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(PunchShapeDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<PunchShapeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PunchShapeDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(PunchShapeEntity entity) {
        LambdaUpdateWrapper<PunchShapeDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PunchShapeDO::getId, entity.getId());
        updateWrapper.set(PunchShapeDO::getUpdateTime, new Date());
        updateWrapper.set(PunchShapeDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new PunchShapeDO(), updateWrapper);
    }

    @Override
    public PunchShapeEntity getOneByTurnoverLabel(String filmTurnoverLabel) {
        LambdaQueryWrapper<PunchShapeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PunchShapeDO::getFilmApplicationLabel, filmTurnoverLabel);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<PunchShapeEntity> listByConditions(String orderId, String materialCode) {
        LambdaQueryWrapper<PunchShapeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PunchShapeDO::getOrderId, orderId);
        queryWrapper.eq(PunchShapeDO::getMaterialCode, materialCode);
        queryWrapper.apply("(turnover_quantity - use_count > 0) and create_time >= DATE_SUB(NOW(), INTERVAL 48 HOUR) ");
        queryWrapper.orderByAsc(PunchShapeDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateUseNum(String filmTurnoverLabel, Integer turnoverQuantity) {
        LambdaUpdateWrapper<PunchShapeDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PunchShapeDO::getFilmApplicationLabel, filmTurnoverLabel);
        updateWrapper.set(PunchShapeDO::getUseCount, turnoverQuantity);
        return super.update(new PunchShapeDO(), updateWrapper);
    }
}
