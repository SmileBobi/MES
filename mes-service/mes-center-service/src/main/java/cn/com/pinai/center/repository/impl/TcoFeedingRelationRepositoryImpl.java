package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoFeedingRelationDO;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationQueryEntity;
import cn.com.pinai.center.converter.TcoFeedingRelationConverter;
import cn.com.pinai.center.mapper.TcoFeedingRelationMapper;
import cn.com.pinai.center.repository.TcoFeedingRelationRepository;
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

@Repository
public class TcoFeedingRelationRepositoryImpl extends ServiceImpl<TcoFeedingRelationMapper, TcoFeedingRelationDO> implements TcoFeedingRelationRepository {
    @Resource
    private TcoFeedingRelationConverter feedingConverter;

    @Override
    public void add(TcoFeedingRelationEntity tcoFeedingEntity) {
        super.save(feedingConverter.entityToDo(tcoFeedingEntity));
    }

    @Override
    public void edit(TcoFeedingRelationEntity feedingEntity) {
        LambdaUpdateWrapper<TcoFeedingRelationDO> updateWrapper = Wrappers.lambdaUpdate();
        TcoFeedingRelationDO feedingDO = feedingConverter.entityToDo(feedingEntity);
        updateWrapper.eq(TcoFeedingRelationDO::getMaterialCode, feedingDO.getMaterialCode());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String materialCode) {
        LambdaQueryWrapper<TcoFeedingRelationDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(TcoFeedingRelationDO::getMaterialCode, materialCode);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<TcoFeedingRelationEntity> pageQuery(TcoFeedingRelationQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoFeedingRelationDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(TcoFeedingRelationDO::getCreateTime);
        Page<TcoFeedingRelationDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return feedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public TcoFeedingRelationEntity getEntityByMaterialCode(String materialCode) {
        LambdaQueryWrapper<TcoFeedingRelationDO> queryWrapper = Wrappers.lambdaQuery(TcoFeedingRelationDO.class);
        return feedingConverter.doToEntity(super.getOne(queryWrapper.eq(TcoFeedingRelationDO::getMaterialCode, materialCode)));
    }

    @Override
    public List<TcoFeedingRelationEntity> list(TcoFeedingRelationQueryEntity feedingQueryEntity) {
        LambdaQueryWrapper<TcoFeedingRelationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        queryWrapper.like(TcoFeedingRelationDO::getMaterialCode, feedingQueryEntity.getMaterialCode());
        return feedingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Integer getFeedingCount() {
        LambdaQueryWrapper<TcoFeedingRelationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(new TcoFeedingRelationQueryEntity());
        List<TcoFeedingRelationEntity> feedingList = feedingConverter.dosToEntities(super.list(queryWrapper));
        return feedingList.size() > 0 ? feedingList.size() : 0;
    }

}
