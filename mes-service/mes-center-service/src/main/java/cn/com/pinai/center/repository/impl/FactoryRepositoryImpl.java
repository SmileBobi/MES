package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FactoryDo;
import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.center.bean.entity.FactoryQueryEntity;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.converter.FactoryConverter;
import cn.com.pinai.center.mapper.FactoryMapper;
import cn.com.pinai.center.repository.FactoryRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.segments.MergeSegments;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class FactoryRepositoryImpl extends ServiceImpl<FactoryMapper, FactoryDo> implements FactoryRepository {

    @Resource
    private FactoryConverter factoryConverter;

    @Resource
    private FactoryMapper factoryMapper;

    @Override
    public PageResult<FactoryEntity> factoryPageQuery(FactoryQueryEntity factoryQueryEntity) {
        LambdaQueryWrapper<FactoryDo> wrapper = MybatisQueryHelper.buildQueryWrapper(factoryQueryEntity);
        wrapper.orderByDesc(FactoryDo::getCreateTime);
        Page<FactoryDo> page = new Page<>(factoryQueryEntity.getPageIndex(), factoryQueryEntity.getPageSize());
        Page<FactoryDo> pageResult = factoryMapper.selectPage(page, wrapper);
        return factoryConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public FactoryEntity getByName(String name) {
        LambdaQueryWrapper<FactoryDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FactoryDo::getName, name);
        return factoryConverter.doToEntity(factoryMapper.selectOne(queryWrapper));
    }

    @Override
    public boolean insertFactory(FactoryEntity factoryEntity) {
        FactoryDo factoryDo = factoryConverter.entityToDo(factoryEntity);
        return super.save(factoryDo);
    }

    @Override
    public boolean updateFactory(FactoryEntity factoryEntity) {
        FactoryDo factoryDo = factoryConverter.entityToDo(factoryEntity);
        factoryDo.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(factoryDo);
    }

    @Override
    public List<FactoryEntity> factoryQueryAll() {
        LambdaQueryWrapper<FactoryDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FactoryDo::getStatus, CheckStatusType.CHECKED);
        return factoryConverter.dosToEntities(factoryMapper.selectList(queryWrapper));
    }

    @Override
    public FactoryEntity getById(Long id) {
        return factoryConverter.doToEntity(factoryMapper.selectById(id));
    }

    @Override
    public boolean delFactory(Long id) {
        return factoryMapper.deleteById(id) >= 0;
    }

    @Override
    public FactoryEntity getEntityByFactoryId(String factoryId) {
        LambdaQueryWrapper<FactoryDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FactoryDo::getStatus, CheckStatusType.CHECKED);
        queryWrapper.eq(FactoryDo::getCode, factoryId);
        return factoryConverter.doToEntity(super.getOne(queryWrapper));
    }
}
