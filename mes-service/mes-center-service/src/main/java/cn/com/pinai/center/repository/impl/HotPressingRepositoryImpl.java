package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.HotPressingDO;
import cn.com.pinai.center.bean.entity.HotPressingEntity;
import cn.com.pinai.center.bean.entity.HotPressingQueryEntity;
import cn.com.pinai.center.converter.HotPressingConverter;
import cn.com.pinai.center.mapper.HotPressingMapper;
import cn.com.pinai.center.repository.HotPressingRepository;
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
public class HotPressingRepositoryImpl extends ServiceImpl<HotPressingMapper, HotPressingDO> implements HotPressingRepository {

    @Resource
    private HotPressingConverter converter;

    @Resource
    private HotPressingMapper hotPressingMapper;

    @Override
    public boolean add(HotPressingEntity hotPressingEntity) {
        HotPressingDO hotPressingDO = converter.entityToDo(hotPressingEntity);
        return super.save(hotPressingDO);
    }

    @Override
    public boolean addBatch(List<HotPressingEntity> list) {
        List<HotPressingDO> dolist = converter.entitiesToDos(list);
        return super.saveBatch(dolist);
    }

    @Override
    public PageResult<HotPressingEntity> pageQuery(HotPressingQueryEntity hotPressingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<HotPressingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(hotPressingQueryEntity);
        queryWrapper.orderByDesc(HotPressingDO::getCreateTime);
        Page<HotPressingDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<HotPressingDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<HotPressingEntity> listQuery(HotPressingQueryEntity hotPressingQueryEntity) {
        LambdaQueryWrapper<HotPressingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(hotPressingQueryEntity);
        queryWrapper.orderByDesc(HotPressingDO::getCreateTime);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<HotPressingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(HotPressingDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(HotPressingEntity hotPressingEntity) {
        LambdaUpdateWrapper<HotPressingDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(HotPressingDO::getId, hotPressingEntity.getId());
        updateWrapper.set(HotPressingDO::getUpdateTime, new Date());
        updateWrapper.set(HotPressingDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new HotPressingDO(), updateWrapper);
    }

    @Override
    public HotPressingEntity getOneByTurnoverLabel(String filmApplicationLabel) {
        LambdaQueryWrapper<HotPressingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(HotPressingDO::getFilmApplicationLabel, filmApplicationLabel);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<HotPressingEntity> listByConditions(String orderId, String materialCode) {
        LambdaQueryWrapper<HotPressingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(HotPressingDO::getOrderId, orderId);
        queryWrapper.eq(HotPressingDO::getMaterialCode, materialCode);
        queryWrapper.apply("(turnover_quantity - use_count > 0) and create_time >= DATE_SUB(NOW(), INTERVAL 48 HOUR)");
        queryWrapper.orderByAsc(HotPressingDO::getId);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateUseCount(HotPressingEntity hotPressingEntity) {
        LambdaUpdateWrapper<HotPressingDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(HotPressingDO::getId, hotPressingEntity.getId());
        updateWrapper.set(HotPressingDO::getUseCount, hotPressingEntity.getTurnoverQuantity());
        updateWrapper.set(HotPressingDO::getUpdateTime, new Date());
        updateWrapper.set(HotPressingDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new HotPressingDO(), updateWrapper);
    }
}
