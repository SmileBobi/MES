package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.C0001LabelDO;
import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.center.converter.C0001LabelConverter;
import cn.com.pinai.center.mapper.C0001LabelMapper;
import cn.com.pinai.center.repository.C0001LabelRepository;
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
public class C0001LabelRepositoryImpl extends ServiceImpl<C0001LabelMapper, C0001LabelDO> implements C0001LabelRepository {
    @Resource
    private C0001LabelConverter feedingConverter;

    @Override
    public void add(List<C0001LabelEntity> entityList) {
        super.saveBatch(feedingConverter.entitiesToDos(entityList));
    }

    @Override
    public void edit(C0001LabelEntity entity) {
        LambdaUpdateWrapper<C0001LabelDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(C0001LabelDO::getId, entity.getId());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(Long id) {
        LambdaQueryWrapper<C0001LabelDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(C0001LabelDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<C0001LabelEntity> pageQuery(C0001LabelQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<C0001LabelDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(C0001LabelDO::getCreateTime);
        Page<C0001LabelDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return feedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public C0001LabelEntity getOne(Long id) {
        LambdaQueryWrapper<C0001LabelDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(C0001LabelDO::getId, id);
        return feedingConverter.doToEntity(super.getOne(queryWrapper));
    }

}
