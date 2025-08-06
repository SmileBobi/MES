package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CuLabelDO;
import cn.com.pinai.center.bean.entity.CuLabelEntity;
import cn.com.pinai.center.bean.entity.CuLabelQueryEntity;
import cn.com.pinai.center.converter.CuLabelConverter;
import cn.com.pinai.center.mapper.CuLabelMapper;
import cn.com.pinai.center.repository.CuLabelRepository;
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
    * cu标签 数据操作层
    * </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Repository
public class CuLabelRepositoryImpl extends ServiceImpl<CuLabelMapper, CuLabelDO> implements
CuLabelRepository {

    @Resource
    private CuLabelConverter cuLabelConverter;

    @Override
    public boolean add(CuLabelEntity cuLabelEntity) {
        CuLabelDO cuLabelDO = cuLabelConverter.entityToDo
(cuLabelEntity);
        return super.save(cuLabelDO);
    }

    @Override
    public boolean edit(CuLabelEntity cuLabelEntity) {
        LambdaUpdateWrapper<CuLabelDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new CuLabelDO(), updateWrapper);
    }

    @Override
    public PageResult<CuLabelEntity> pageQuery(CuLabelQueryEntity cuLabelQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CuLabelDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(cuLabelQueryEntity);
        Page<CuLabelDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return cuLabelConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<CuLabelEntity> list(CuLabelQueryEntity cuLabelQueryEntity) {
        LambdaQueryWrapper<CuLabelDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(cuLabelQueryEntity);
        return cuLabelConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public CuLabelEntity getByMaterialProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<CuLabelDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CuLabelDO::getMaterialProductionCode, materialProductionCode);
        return cuLabelConverter.doToEntity(super.getOne(queryWrapper));
    }
}