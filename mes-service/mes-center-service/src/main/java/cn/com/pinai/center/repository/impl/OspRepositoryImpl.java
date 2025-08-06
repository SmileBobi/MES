package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.OspDO;
import cn.com.pinai.center.bean.entity.OspEntity;
import cn.com.pinai.center.bean.entity.OspQueryEntity;
import cn.com.pinai.center.converter.OspConverter;
import cn.com.pinai.center.mapper.OspMapper;
import cn.com.pinai.center.repository.OspRepository;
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
public class OspRepositoryImpl extends ServiceImpl<OspMapper, OspDO> implements OspRepository {

    @Resource
    private OspConverter converter;

    @Resource
    private OspMapper mapper;

    @Override
    public boolean add(OspEntity entity) {
        OspDO ospDO = converter.entityToDo(entity);
        return super.save(ospDO);
    }

    @Override
    public boolean addBatch(List<OspEntity> list) {
        List<OspDO> dolist = converter.entitiesToDos(list);
        return super.saveBatch(dolist);
    }

    @Override
    public PageResult<OspEntity> pageQuery(OspQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<OspDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(OspDO::getCreateTime);
        Page<OspDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<OspDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<OspEntity> listQuery(OspQueryEntity queryEntity) {
        LambdaQueryWrapper<OspDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(OspDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<OspDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(OspDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(OspEntity entity) {
        LambdaUpdateWrapper<OspDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(OspDO::getId, entity.getId());
        updateWrapper.set(OspDO::getUpdateTime, new Date());
        updateWrapper.set(OspDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new OspDO(), updateWrapper);
    }

    @Override
    public OspEntity getOneByTurnoverLabel(String filmApplicationLabel) {
        LambdaQueryWrapper<OspDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(OspDO::getFilmApplicationLabel, filmApplicationLabel);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<OspEntity> listByConditions(String orderId, String materialCode) {
        LambdaQueryWrapper<OspDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(OspDO::getOrderId, orderId);
        queryWrapper.eq(OspDO::getMaterialCode, materialCode);
        queryWrapper.apply("(turnover_quantity - use_count > 0) and create_time >= DATE_SUB(NOW(), INTERVAL 48 HOUR)");
        queryWrapper.orderByAsc(OspDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateUseCount(OspEntity entity) {
        LambdaUpdateWrapper<OspDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(OspDO::getId, entity.getId());
        updateWrapper.set(OspDO::getUseCount, entity.getTurnoverQuantity());
        updateWrapper.set(OspDO::getUpdateTime, new Date());
        updateWrapper.set(OspDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new OspDO(), updateWrapper);
    }
}
