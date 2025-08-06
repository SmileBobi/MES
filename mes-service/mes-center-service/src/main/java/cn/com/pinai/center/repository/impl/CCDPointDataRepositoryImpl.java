package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CCDPointDataDO;
import cn.com.pinai.center.bean.entity.CCDPointDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataQueryEntity;
import cn.com.pinai.center.converter.CCDPointDataConverter;
import cn.com.pinai.center.mapper.CCDPointDataMapper;
import cn.com.pinai.center.repository.CCDPointDataRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 * <p>
 * 数据操作层
 * </p>
 */
@Repository
public class CCDPointDataRepositoryImpl extends ServiceImpl<CCDPointDataMapper, CCDPointDataDO> implements CCDPointDataRepository {

    @Resource
    private CCDPointDataConverter pointDataConverter;

    @Resource
    private CCDPointDataMapper pointDataMapper;

    @Override
    public boolean add(CCDPointDataEntity pointDataEntity) {
        CCDPointDataDO pointDataDO = pointDataConverter.entityToDo(pointDataEntity);
        return super.save(pointDataDO);
    }

    @Override
    public PageResult<CCDPointDataEntity> pageQuery(CCDPointDataQueryEntity pointDataQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CCDPointDataDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(pointDataQueryEntity);
        queryWrapper.orderByDesc(CCDPointDataDO::getCreateTime);
        Page<CCDPointDataDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return pointDataConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

}