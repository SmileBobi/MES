package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoFeedingConfirmDO;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmQueryEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingQueryEntity;
import cn.com.pinai.center.converter.TcoFeedingConfirmConverter;
import cn.com.pinai.center.mapper.TcoFeedingConfirmMapper;
import cn.com.pinai.center.repository.TcoFeedingConfirmRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.netty.util.internal.StringUtil;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class TcoFeedingConfirmRepositoryImpl extends ServiceImpl<TcoFeedingConfirmMapper, TcoFeedingConfirmDO> implements TcoFeedingConfirmRepository {
    @Resource
    private TcoFeedingConfirmConverter feedingConverter;

    @Override
    public void add(TcoFeedingConfirmEntity tcoFeedingEntity) {
        super.save(feedingConverter.entityToDo(tcoFeedingEntity));
    }

    @Override
    public void edit(TcoFeedingConfirmEntity feedingEntity) {
        LambdaUpdateWrapper<TcoFeedingConfirmDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingConfirmDO feedingDO = feedingConverter.entityToDo(feedingEntity);
        updateWrapper.eq(TcoFeedingConfirmDO::getId, feedingDO.getId());
        updateWrapper.set(TcoFeedingConfirmDO::getDeductionOfRemainingQuantity, feedingDO.getDeductionOfRemainingQuantity());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(TcoFeedingConfirmDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<TcoFeedingConfirmEntity> pageQuery(TcoFeedingConfirmQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(TcoFeedingConfirmDO::getCreateTime);
        Page<TcoFeedingConfirmDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return feedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public TcoFeedingConfirmEntity getEntityByMaterialCode(String materialCode) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = Wrappers.lambdaQuery(TcoFeedingConfirmDO.class);
        return feedingConverter.doToEntity(super.getOne(queryWrapper.eq(TcoFeedingConfirmDO::getMaterialCode, materialCode)));
    }

    @Override
    public List<TcoFeedingConfirmEntity> list(TcoFeedingConfirmQueryEntity feedingQueryEntity) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        queryWrapper.like(TcoFeedingConfirmDO::getMaterialCode, feedingQueryEntity.getMaterialCode());
        return feedingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Integer getFeedingCount() {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(new TcoFeedingQueryEntity());
        List<TcoFeedingConfirmEntity> feedingList = feedingConverter.dosToEntities(super.list(queryWrapper));
        return feedingList.size() > 0 ? feedingList.size() : 0;
    }

    @Override
    public boolean confirm(String id) {
        LambdaUpdateWrapper<TcoFeedingConfirmDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoFeedingConfirmDO::getId, id);
        updateWrapper.eq(TcoFeedingConfirmDO::getConfirmStatus, ConfirmStatusEnum.FAIL.getStatus());
        updateWrapper.set(TcoFeedingConfirmDO::getConfirmStatus, ConfirmStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(TcoFeedingConfirmDO::getConfirmUser, TokenHelper.getUsername());
        updateWrapper.set(TcoFeedingConfirmDO::getConfirmTime, new Date());
        return super.update(new TcoFeedingConfirmDO(), updateWrapper);
    }

    @Override
    public TcoFeedingConfirmEntity getOne(String id) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingConfirmDO::getId, id);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean addPrintQuantity(Integer feedingId, Integer count) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingConfirmDO::getId, feedingId);
        TcoFeedingConfirmEntity tcoFeedingEntity = feedingConverter.doToEntity(super.getOne(queryWrapper));
        LambdaUpdateWrapper<TcoFeedingConfirmDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoFeedingConfirmDO::getId, feedingId);
        updateWrapper.set(TcoFeedingConfirmDO::getPrintedQuantity, tcoFeedingEntity.getPrintedQuantity() + count);
        return super.update(new TcoFeedingConfirmDO(), updateWrapper);
    }

    @Override
    public TcoFeedingConfirmEntity getOneById(Integer feedingId) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingConfirmDO::getId, feedingId);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public TcoFeedingConfirmEntity getLastByFeedingId(Integer feedingId) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoFeedingConfirmDO::getFeedingId, feedingId);
        queryWrapper.orderByDesc(TcoFeedingConfirmDO::getCreateTime);
        queryWrapper.last(" limit 1");
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public TcoFeedingConfirmEntity getOneByCondition(String productionLineId, String finishedProductMaterialCode, String shipmentItemNo) {
        LambdaQueryWrapper<TcoFeedingConfirmDO> queryWrapper = Wrappers.lambdaQuery();
        if (!StringUtil.isNullOrEmpty(finishedProductMaterialCode)) {
            queryWrapper.eq(TcoFeedingConfirmDO::getFinishedProductMaterialCode, finishedProductMaterialCode);
        }
        queryWrapper.eq(TcoFeedingConfirmDO::getProductionLineId, productionLineId);
        queryWrapper.eq(TcoFeedingConfirmDO::getShipmentItemNo, shipmentItemNo);
        queryWrapper.orderByDesc(TcoFeedingConfirmDO::getCreateTime).last("limit 1");
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }
}
