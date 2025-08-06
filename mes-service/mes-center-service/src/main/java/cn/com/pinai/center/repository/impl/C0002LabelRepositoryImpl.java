package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.C0002LabelDO;
import cn.com.pinai.center.bean.entity.C0002LabelEntity;
import cn.com.pinai.center.bean.entity.C0002LabelQueryEntity;
import cn.com.pinai.center.converter.C0002LabelConverter;
import cn.com.pinai.center.mapper.C0002LabelMapper;
import cn.com.pinai.center.repository.C0002LabelRepository;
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
public class C0002LabelRepositoryImpl extends ServiceImpl<C0002LabelMapper, C0002LabelDO> implements C0002LabelRepository {
    @Resource
    private C0002LabelConverter c0002LabelConverter;

    @Override
    public boolean add(C0002LabelEntity entity) {
        return super.save(c0002LabelConverter.entityToDo(entity));
    }

    @Override
    public void addList(List<C0002LabelEntity> entityList) {
        super.saveBatch(c0002LabelConverter.entitiesToDos(entityList));
    }

    @Override
    public void edit(C0002LabelEntity entity) {
        LambdaUpdateWrapper<C0002LabelDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(C0002LabelDO::getId, entity.getId());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(Long id) {
        LambdaQueryWrapper<C0002LabelDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(C0002LabelDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<C0002LabelEntity> pageQuery(C0002LabelQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<C0002LabelDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(C0002LabelDO::getCreateTime);
        Page<C0002LabelDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return c0002LabelConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public C0002LabelEntity getOne(Long id) {
        LambdaQueryWrapper<C0002LabelDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(C0002LabelDO::getId, id);
        return c0002LabelConverter.doToEntity(super.getOne(queryWrapper));
    }

}
