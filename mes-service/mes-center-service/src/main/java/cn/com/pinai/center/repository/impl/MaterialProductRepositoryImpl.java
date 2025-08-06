package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialProductDO;
import cn.com.pinai.center.bean.entity.MaterialProductEntity;
import cn.com.pinai.center.bean.entity.MaterialProductQueryEntity;
import cn.com.pinai.center.converter.MaterialProductConverter;
import cn.com.pinai.center.mapper.MaterialProductMapper;
import cn.com.pinai.center.repository.MaterialProductRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 物料产品表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 19:45:54
 */
@Repository
public class MaterialProductRepositoryImpl extends ServiceImpl<MaterialProductMapper, MaterialProductDO> implements
        MaterialProductRepository {

    @Resource
    private MaterialProductConverter materialProductConverter;

    @Override
    public boolean add(MaterialProductEntity materialProductEntity) {
        MaterialProductDO materialProductDO = materialProductConverter.entityToDo
                (materialProductEntity);
        return super.save(materialProductDO);
    }

    @Override
    public boolean edit(MaterialProductEntity materialProductEntity) {
        LambdaUpdateWrapper<MaterialProductDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(updateWrapper);
    }

    @Override
    public boolean delete(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProductDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProductDO::getMaterialProductCode, materialProductionCode);
        return super.remove(queryWrapper);
    }

    @Override
    public PageResult<MaterialProductEntity> pageQuery(MaterialProductQueryEntity materialProductQueryEntity,
                                                       PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialProductDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialProductQueryEntity);
        Page<MaterialProductDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return materialProductConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<MaterialProductEntity> list(MaterialProductQueryEntity materialProductQueryEntity) {
        LambdaQueryWrapper<MaterialProductDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialProductQueryEntity);
        return materialProductConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public MaterialProductEntity getOne(String materialProductCode) {
        LambdaQueryWrapper<MaterialProductDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProductDO::getMaterialProductCode, materialProductCode);
        return materialProductConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateCurrentProduce(String materialProductCode, String currentProcedure) {
        LambdaUpdateWrapper<MaterialProductDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProductDO::getMaterialProductCode, materialProductCode);
        updateWrapper.set(MaterialProductDO::getCurrentProcedure, currentProcedure);
        return super.update(updateWrapper);
    }

    @Override
    public boolean updatePackageType(String materialProductCode, String packageType) {
        LambdaUpdateWrapper<MaterialProductDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProductDO::getMaterialProductCode, materialProductCode);
        updateWrapper.set(MaterialProductDO::getPackageType, packageType);
        return super.update(updateWrapper);
    }

    @Override
    public List<MaterialProductEntity> getProductionEntityListByOrderId(String orderId) {
        LambdaQueryWrapper<MaterialProductDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProductDO::getOrderId, orderId);
        return materialProductConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean updateProductionCode(String newProductionCode, String oldProductionCode) {
        LambdaUpdateWrapper<MaterialProductDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProductDO::getMaterialProductCode, oldProductionCode);
        updateWrapper.set(MaterialProductDO::getMaterialProductCode, newProductionCode);
        return super.update(new MaterialProductDO(), updateWrapper);
    }

    @Override
    public MaterialProductEntity getFirstProductionByPackageCode(String boxNumber) {
        LambdaQueryWrapper<MaterialProductDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProductDO::getPackageType, boxNumber);
        queryWrapper.orderByDesc(MaterialProductDO::getCreateTime);
        queryWrapper.last("limit 1");
        return materialProductConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<String> queryMaterialCodeByPackageCode(String packageCode) {
        List<Object> objectList =super.listObjs(new LambdaQueryWrapper<MaterialProductDO>().select(MaterialProductDO::getMaterialProductCode).eq(MaterialProductDO::getPackageType,packageCode));
        if(CollectionUtils.isNotEmpty(objectList)){
            return objectList.stream().map(Object::toString).collect(Collectors.toList());
        }
       return null;
    }

    @Override
    public Long countByPackageCode(String packageCode) {
        return super.count(new LambdaQueryWrapper<MaterialProductDO>().select(MaterialProductDO::getMaterialProductCode).eq(MaterialProductDO::getPackageType,packageCode));
    }
}