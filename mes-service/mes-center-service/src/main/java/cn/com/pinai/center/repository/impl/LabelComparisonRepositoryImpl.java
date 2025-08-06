package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.LabelComparisonDO;
import cn.com.pinai.center.bean.entity.LabelComparisonEntity;
import cn.com.pinai.center.bean.entity.LabelComparisonQueryEntity;
import cn.com.pinai.center.converter.LabelComparisonConverter;
import cn.com.pinai.center.mapper.LabelComparisonMapper;
import cn.com.pinai.center.repository.LabelComparisonRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 * @author ljz
 */
@Repository
public class LabelComparisonRepositoryImpl
        extends ServiceImpl<LabelComparisonMapper, LabelComparisonDO>
        implements LabelComparisonRepository {

    @Resource
    private LabelComparisonConverter LabelComparisonConverter;

    @Resource
    private LabelComparisonMapper labelComparisonMapper;


    @Override
    public PageResult<LabelComparisonEntity> pageQuery(LabelComparisonQueryEntity LabelComparisonQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<LabelComparisonDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(LabelComparisonQueryEntity);
        queryWrapper.orderByDesc(LabelComparisonDO::getCreateTime);
        Page<LabelComparisonDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<LabelComparisonDO> pageResult = super.page(page, queryWrapper);
        return LabelComparisonConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean add(LabelComparisonEntity labelComparisonEntity) {
        LabelComparisonDO labelComparisonDO = LabelComparisonConverter.entityToDo(labelComparisonEntity);
        return super.save(labelComparisonDO);
    }


}
