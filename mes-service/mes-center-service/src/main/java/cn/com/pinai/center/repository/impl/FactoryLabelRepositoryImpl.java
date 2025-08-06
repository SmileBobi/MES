package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FactoryLabelDO;
import cn.com.pinai.center.bean.entity.FactoryLabelEntity;
import cn.com.pinai.center.bean.entity.FactoryLabelQueryEntity;
import cn.com.pinai.center.converter.FactoryLabelConverter;
import cn.com.pinai.center.mapper.FactoryLabelMapper;
import cn.com.pinai.center.repository.FactoryLabelRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 * @author linpl
 */
@Repository
public class FactoryLabelRepositoryImpl
        extends ServiceImpl<FactoryLabelMapper, FactoryLabelDO>
        implements FactoryLabelRepository {

    @Resource
    private FactoryLabelConverter factoryLabelConverter;

    @Override
    public void add(FactoryLabelEntity factoryLabelEntity) {
        FactoryLabelDO factoryLabelDO = factoryLabelConverter.entityToDo(factoryLabelEntity);
        super.save(factoryLabelDO);
    }


    @Override
    public PageResult<FactoryLabelEntity> pageQuery(FactoryLabelQueryEntity factoryLabelQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<FactoryLabelDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(factoryLabelQueryEntity);
        queryWrapper.orderByDesc(FactoryLabelDO::getCreateTime);
        Page<FactoryLabelDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<FactoryLabelDO> pageResult = super.page(page, queryWrapper);
        return factoryLabelConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public FactoryLabelEntity geOneByFactoryCode(String factoryCode) {
        LambdaQueryWrapper<FactoryLabelDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FactoryLabelDO::getPackageCode, factoryCode);
        return factoryLabelConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String packageCode) {
        LambdaQueryWrapper<FactoryLabelDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FactoryLabelDO::getPackageCode, packageCode);
        return super.remove(queryWrapper);
    }
}
