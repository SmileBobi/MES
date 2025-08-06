package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoInsideFeedingDO;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingQueryEntity;
import cn.com.pinai.center.converter.TcoInsideFeedingConverter;
import cn.com.pinai.center.mapper.TcoInsideFeedingMapper;
import cn.com.pinai.center.repository.TcoInsideFeedingRepository;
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
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class TcoInsideFeedingRepositoryImpl extends ServiceImpl<TcoInsideFeedingMapper, TcoInsideFeedingDO> implements TcoInsideFeedingRepository {
    @Resource
    private TcoInsideFeedingConverter tcoInsideFeedingConverter;

    @Override
    public void add(TcoInsideFeedingEntity tcoFeedingEntity) {
        super.save(tcoInsideFeedingConverter.entityToDo(tcoFeedingEntity));
    }

    @Override
    public void edit(TcoInsideFeedingEntity feedingEntity) {
        LambdaUpdateWrapper<TcoInsideFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoInsideFeedingDO feedingDO = tcoInsideFeedingConverter.entityToDo(feedingEntity);
        updateWrapper.eq(TcoInsideFeedingDO::getMaterialCode, feedingDO.getMaterialCode());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<TcoInsideFeedingDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(TcoInsideFeedingDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<TcoInsideFeedingEntity> pageQuery(TcoInsideFeedingQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoInsideFeedingDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(TcoInsideFeedingDO::getCreateTime);
        Page<TcoInsideFeedingDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return tcoInsideFeedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public TcoInsideFeedingEntity getEntityByMaterialCode(String materialCode) {
        LambdaQueryWrapper<TcoInsideFeedingDO> queryWrapper = Wrappers.lambdaQuery(TcoInsideFeedingDO.class);
        return tcoInsideFeedingConverter.doToEntity(super.getOne(queryWrapper.eq(TcoInsideFeedingDO::getMaterialCode, materialCode)));
    }

    @Override
    public List<TcoInsideFeedingEntity> list(TcoInsideFeedingQueryEntity feedingQueryEntity) {
        LambdaQueryWrapper<TcoInsideFeedingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        queryWrapper.like(TcoInsideFeedingDO::getMaterialCode, feedingQueryEntity.getMaterialCode());
        return tcoInsideFeedingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Integer getFeedingCount() {
        LambdaQueryWrapper<TcoInsideFeedingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(new TcoInsideFeedingQueryEntity());
        List<TcoInsideFeedingEntity> feedingList = tcoInsideFeedingConverter.dosToEntities(super.list(queryWrapper));
        return feedingList.size() > 0 ? feedingList.size() : 0;
    }

    @Override
    public boolean confirm(String id) {
        LambdaUpdateWrapper<TcoInsideFeedingDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoInsideFeedingDO::getId, id);
        updateWrapper.eq(TcoInsideFeedingDO::getConfirmStatus, ConfirmStatusEnum.FAIL.getStatus());
        updateWrapper.set(TcoInsideFeedingDO::getConfirmStatus, ConfirmStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(TcoInsideFeedingDO::getConfirmUser, TokenHelper.getUsername());
        updateWrapper.set(TcoInsideFeedingDO::getConfirmTime, new Date());
        return super.update(new TcoInsideFeedingDO(), updateWrapper);
    }

    @Override
    public TcoInsideFeedingEntity getOne(String id) {
        LambdaQueryWrapper<TcoInsideFeedingDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoInsideFeedingDO::getId, id);
        return tcoInsideFeedingConverter.doToEntity(super.getOne(queryWrapper));
    }
}
