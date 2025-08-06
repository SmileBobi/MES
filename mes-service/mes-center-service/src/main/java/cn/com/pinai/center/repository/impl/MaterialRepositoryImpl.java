package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialImportEntity;
import cn.com.pinai.center.bean.entity.MaterialQueryEntity;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.converter.MaterialConverter;
import cn.com.pinai.center.mapper.MaterialMapper;
import cn.com.pinai.center.repository.MaterialRepository;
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
import java.util.Date;
import java.util.List;

@Repository
public class MaterialRepositoryImpl extends ServiceImpl<MaterialMapper, MaterialDo> implements MaterialRepository {

    @Resource
    private MaterialConverter materialConverter;

    @Resource
    private MaterialMapper materialMapper;

    @Override
    public PageResult<MaterialEntity> materialPageQuery(MaterialQueryEntity materialQueryEntity) {
        LambdaQueryWrapper<MaterialDo> wrapper = MybatisQueryHelper.buildQueryWrapper(materialQueryEntity);
        wrapper.orderByDesc(MaterialDo::getCreateTime);
        Page<MaterialDo> page = new Page<>(materialQueryEntity.getPageIndex(), materialQueryEntity.getPageSize());
        Page<MaterialDo> pageResult = materialMapper.selectPage(page, wrapper);
        return materialConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public MaterialEntity getMaterialByMaterialCode(String code) {
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery(MaterialDo.class);
        queryWrapper.eq(MaterialDo::getCode, code);
        return materialConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public MaterialEntity getById(Long id) {
        return materialConverter.doToEntity(materialMapper.selectById(id));
    }

    @Override
    public boolean updateMaterial(MaterialEntity materialEntity) {
        MaterialDo materialDo = materialConverter.entityToDo(materialEntity);
        materialDo.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(materialDo);
    }

    @Override
    public boolean editMaterial(MaterialEntity materialEntity) {
        LambdaUpdateWrapper<MaterialDo> wrapper = Wrappers.lambdaUpdate();
        wrapper.eq(MaterialDo::getId,materialEntity.getId());
        wrapper.set(MaterialDo::getUpdateTime,new Date());
        wrapper.set(MaterialDo::getUpdateUser,TokenHelper.getUsername());
        wrapper.set(MaterialDo::getIsLock,materialEntity.getIsLock());
        wrapper.set(MaterialDo::getIsLimit,materialEntity.getIsLimit());
        wrapper.set(MaterialDo::getCuNum,materialEntity.getCuNum());
        wrapper.set(MaterialDo::getPackageNum,materialEntity.getPackageNum());
        return super.update(wrapper);
    }

    @Override
    public boolean delMaterial(Long id) {
        return materialMapper.deleteById(id) >= 0;
    }

    @Override
    public boolean delete(String materialCode) {
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialDo::getCode, materialCode);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(MaterialImportEntity entity) {
        MaterialDo materialDo = materialConverter.entityToDo(entity);
        LambdaUpdateWrapper<MaterialDo> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialDo::getCode, materialDo.getCode());
        updateWrapper.set(MaterialDo::getName, materialDo.getName());
        updateWrapper.set(MaterialDo::getNorms, materialDo.getNorms());
        updateWrapper.set(MaterialDo::getSign, materialDo.getSign());
        updateWrapper.set(MaterialDo::getType, materialDo.getType());
        updateWrapper.set(MaterialDo::getMaterialGroup, materialDo.getMaterialGroup());
        updateWrapper.set(MaterialDo::getSource, materialDo.getSource());
        updateWrapper.set(MaterialDo::getCompany, materialDo.getCompany());
        updateWrapper.set(MaterialDo::getWarehouse, materialDo.getWarehouse());
        updateWrapper.set(MaterialDo::getClassify, materialDo.getClassify());
        updateWrapper.set(MaterialDo::getCuNum, materialDo.getCuNum());
        return super.update(updateWrapper);
    }

    @Override
    public boolean add(MaterialImportEntity entity) {
        MaterialDo materialDo = materialConverter.entityToDo(entity);
        materialDo.setBillState(CheckStatusType.NO_CHECK);
        return materialMapper.insert(materialDo) >= 0;
    }

    @Override
    public MaterialEntity getByName(String materialName){
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery(MaterialDo.class);
        queryWrapper.eq(MaterialDo::getName, materialName);
        return materialConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public MaterialEntity getByCode(String code) {
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery(MaterialDo.class);
        queryWrapper.eq(MaterialDo::getCode, code);
        return materialConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MaterialEntity> queryAll() {
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.orderByAsc(MaterialDo::getBillState);
        return materialConverter.dosToEntities(materialMapper.selectList(queryWrapper));
    }

    @Override
    public List<MaterialEntity> listMaterialByMaterialCode(String materialCode) {
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery(MaterialDo.class);
        queryWrapper.eq(MaterialDo::getCode, materialCode);
        return materialConverter.dosToEntities(list(queryWrapper));
    }

    @Override
    public List<MaterialEntity> list(MaterialQueryEntity materialQueryEntity) {
        LambdaQueryWrapper<MaterialDo> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialQueryEntity);
        return materialConverter.dosToEntities(this.list(queryWrapper));
    }

    @Override
    public List<MaterialEntity> queryAllByCode(String materialCode) {
        LambdaQueryWrapper<MaterialDo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.like(MaterialDo::getCode,materialCode);
        queryWrapper.orderByAsc(MaterialDo::getBillState);
        return materialConverter.dosToEntities(materialMapper.selectList(queryWrapper));
    }
}
