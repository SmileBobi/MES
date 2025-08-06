package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.C0015LabelDO;
import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.center.converter.C0015LabelConverter;
import cn.com.pinai.center.mapper.C0015LabelMapper;
import cn.com.pinai.center.repository.C0015LabelRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class C0015LabelRepositoryImpl extends ServiceImpl<C0015LabelMapper, C0015LabelDO> implements C0015LabelRepository {
    @Resource
    private C0015LabelConverter feedingConverter;

    @Override
    public void add(List<C0015LabelEntity> entityList) {
        super.saveBatch(feedingConverter.entitiesToDos(entityList));
    }

    @Override
    public PageResult<C0015LabelEntity> pageQuery(C0015LabelQueryEntity feedingQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<C0015LabelDO> wrapper = MybatisQueryHelper.buildQueryWrapper(feedingQueryEntity);
        wrapper.orderByDesc(C0015LabelDO::getCreateTime);
        Page<C0015LabelDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return feedingConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

}
