package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FixedAssetDO;
import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.bean.entity.FixedAssetQueryEntity;
import cn.com.pinai.center.converter.FixedAssetConverter;
import cn.com.pinai.center.mapper.FixedAssetMapper;
import cn.com.pinai.center.repository.FixedAssetRepository;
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

/**
* <p>
    * 固定资产表 数据操作层
    * </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
@Repository
public class FixedAssetRepositoryImpl extends ServiceImpl<FixedAssetMapper, FixedAssetDO> implements
FixedAssetRepository {

    @Resource
    private FixedAssetConverter fixedAssetConverter;

    @Override
    public boolean add(FixedAssetEntity fixedAssetEntity) {
        FixedAssetDO fixedAssetDO = fixedAssetConverter.entityToDo
(fixedAssetEntity);
        return super.save(fixedAssetDO);
    }

    @Override
    public boolean edit(FixedAssetEntity fixedAssetEntity) {
        LambdaUpdateWrapper<FixedAssetDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(FixedAssetDO::getTagNum, fixedAssetEntity.getTagNum());
        updateWrapper.set(FixedAssetDO::getType,fixedAssetEntity.getType());
        updateWrapper.set(FixedAssetDO::getName,fixedAssetEntity.getName());
        updateWrapper.set(FixedAssetDO::getDescription,fixedAssetEntity.getDescription());
        updateWrapper.set(FixedAssetDO::getDepartment,fixedAssetEntity.getDepartment());
        updateWrapper.set(FixedAssetDO::getEnableDate,fixedAssetEntity.getEnableDate());
        updateWrapper.set(FixedAssetDO::getUpdateUser,fixedAssetEntity.getUpdateUser());
        updateWrapper.set(FixedAssetDO::getUpdateTime,fixedAssetEntity.getUpdateTime());
        return super.update(new FixedAssetDO(), updateWrapper);
    }

    @Override
    public PageResult<FixedAssetEntity> pageQuery(FixedAssetQueryEntity fixedAssetQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<FixedAssetDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(fixedAssetQueryEntity);
        queryWrapper.orderByDesc(FixedAssetDO::getCreateTime);
        Page<FixedAssetDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return fixedAssetConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<FixedAssetEntity> list(FixedAssetQueryEntity fixedAssetQueryEntity) {
        LambdaQueryWrapper<FixedAssetDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(fixedAssetQueryEntity);
        return fixedAssetConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public FixedAssetEntity getByTagNum(String tagNum) {
        LambdaQueryWrapper<FixedAssetDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FixedAssetDO::getTagNum, tagNum);
        return fixedAssetConverter.doToEntity(super.getOne(queryWrapper));
    }
}