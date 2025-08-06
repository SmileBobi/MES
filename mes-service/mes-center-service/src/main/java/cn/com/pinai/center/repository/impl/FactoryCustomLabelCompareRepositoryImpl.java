package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FactoryCustomLabelCompareDO;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareQueryEntity;
import cn.com.pinai.center.bean.entity.UserEntity;
import cn.com.pinai.center.converter.FactoryCustomLabelCompareConverter;
import cn.com.pinai.center.mapper.FactoryCustomLabelCompareMapper;
import cn.com.pinai.center.repository.FactoryCustomLabelCompareRepository;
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
public class FactoryCustomLabelCompareRepositoryImpl extends ServiceImpl<FactoryCustomLabelCompareMapper, FactoryCustomLabelCompareDO> implements FactoryCustomLabelCompareRepository {
    @Resource
    private FactoryCustomLabelCompareConverter converter;

    @Resource
    private FactoryCustomLabelCompareMapper compareMapper;

    @Override
    public void add(FactoryCustomLabelCompareEntity entity) {
        super.save(converter.entityToDo(entity));
    }

    @Override
    public void edit(FactoryCustomLabelCompareEntity entity) {
        LambdaUpdateWrapper<FactoryCustomLabelCompareDO> updateWrapper = Wrappers.lambdaUpdate();
        FactoryCustomLabelCompareDO feedingDO = converter.entityToDo(entity);
        updateWrapper.eq(FactoryCustomLabelCompareDO::getBatchCode, feedingDO.getBatchCode());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String batchCode) {
        LambdaQueryWrapper<FactoryCustomLabelCompareDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(FactoryCustomLabelCompareDO::getBatchCode, batchCode);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<FactoryCustomLabelCompareEntity> pageQuery(FactoryCustomLabelCompareQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<FactoryCustomLabelCompareDO> wrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        wrapper.orderByDesc(FactoryCustomLabelCompareDO::getCreateTime);
        Page<FactoryCustomLabelCompareDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return converter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public FactoryCustomLabelCompareEntity getEntityByConditons(String batchCode, String customCode) {
        LambdaQueryWrapper<FactoryCustomLabelCompareDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(FactoryCustomLabelCompareDO::getBatchCode, batchCode);
        wrapper.eq(FactoryCustomLabelCompareDO::getCustomCode, customCode);
        return converter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public List<FactoryCustomLabelCompareEntity> list(FactoryCustomLabelCompareQueryEntity queryEntity) {
        LambdaQueryWrapper<FactoryCustomLabelCompareDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        //List<FactoryCustomLabelCompareDO> list = super.list(queryWrapper);
        queryWrapper.like(FactoryCustomLabelCompareDO::getBatchCode,queryEntity.getBatchCode());
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<FactoryCustomLabelCompareEntity> listTcoRetrospectResults(String batchCode) {
        return  compareMapper.getTcoRetrospectResults(batchCode) ;
    }

    @Override
    public UserEntity getUserInfoByUserId(String userId) {
        return compareMapper.getUserInfoByUserId(userId);
    }

}
