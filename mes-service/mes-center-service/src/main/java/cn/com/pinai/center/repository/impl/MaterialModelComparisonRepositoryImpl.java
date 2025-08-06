package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialModelComparisonDo;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonEntity;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonQueryEntity;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.converter.MaterialModelComparisonConverter;
import cn.com.pinai.center.mapper.MaterialModelComparisonMapper;
import cn.com.pinai.center.repository.MaterialModelComparisonRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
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
public class MaterialModelComparisonRepositoryImpl extends ServiceImpl<MaterialModelComparisonMapper, MaterialModelComparisonDo> implements MaterialModelComparisonRepository {

    @Resource
    private MaterialModelComparisonConverter materialConverter;

    @Resource
    private MaterialModelComparisonMapper materialModelComparisonMapper;

    @Override
    public PageResult<MaterialModelComparisonEntity> materialModelComparisonQuery(MaterialModelComparisonQueryEntity materialQueryEntity) {
        LambdaQueryWrapper<MaterialModelComparisonDo> wrapper = MybatisQueryHelper.buildQueryWrapper(materialQueryEntity);
        wrapper.orderByDesc(MaterialModelComparisonDo::getCreateTime);
        Page<MaterialModelComparisonDo> page = new Page<>(materialQueryEntity.getPageIndex(), materialQueryEntity.getPageSize());
        Page<MaterialModelComparisonDo> pageResult = materialModelComparisonMapper.selectPage(page, wrapper);
        return materialConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean updateMaterial(MaterialModelComparisonEntity materialEntity) {
        MaterialModelComparisonDo materialDo = materialConverter.entityToDo(materialEntity);
        materialDo.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(materialDo);
    }

    @Override
    public boolean delMaterial(Long id) {
        return materialModelComparisonMapper.deleteById(id) >= 0;
    }

    @Override
    public boolean delete(String code) {
        LambdaQueryWrapper<MaterialModelComparisonDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialModelComparisonDo::getCode, code);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(MaterialModelComparisonEntity entity) {
        MaterialModelComparisonDo materialDo = materialConverter.entityToDo(entity);
        LambdaUpdateWrapper<MaterialModelComparisonDo> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialModelComparisonDo::getCode, materialDo.getCode());
        updateWrapper.set(MaterialModelComparisonDo::getModel, materialDo.getModel());
        updateWrapper.set(MaterialModelComparisonDo::getLength, materialDo.getLength());
        return super.update(updateWrapper);
    }

    @Override
    public boolean add(MaterialModelComparisonEntity entity) {
        return super.save(materialConverter.entityToDo(entity));
    }

    @Override
    public MaterialModelComparisonEntity getByCode(String code) {
        LambdaQueryWrapper<MaterialModelComparisonDo> queryWrapper = Wrappers.lambdaQuery(MaterialModelComparisonDo.class);
        queryWrapper.eq(MaterialModelComparisonDo::getCode, code);
        return materialConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MaterialModelComparisonEntity> queryAll() {
        LambdaQueryWrapper<MaterialModelComparisonDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByAsc(MaterialModelComparisonDo::getCreateTime);
        queryWrapper.eq(MaterialModelComparisonDo::getBillState,CheckStatusType.CHECKED);
        return materialConverter.dosToEntities(materialModelComparisonMapper.selectList(queryWrapper));
    }

    @Override
    public MaterialModelComparisonEntity getById(Long id) {
        return materialConverter.doToEntity(materialModelComparisonMapper.selectById(id));
    }

    @Override
    public MaterialModelComparisonEntity getOne(String model, String code) {
        LambdaQueryWrapper<MaterialModelComparisonDo> queryWrapper = Wrappers.lambdaQuery(MaterialModelComparisonDo.class);
        queryWrapper.eq(MaterialModelComparisonDo::getModel, model);
        queryWrapper.eq(MaterialModelComparisonDo::getCode, code);
        return materialConverter.doToEntity(super.getOne(queryWrapper));
    }

}
