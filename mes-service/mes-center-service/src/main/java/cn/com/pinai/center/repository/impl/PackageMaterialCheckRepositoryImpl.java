
package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PackageMaterialCheckDO;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckQueryEntity;
import cn.com.pinai.center.converter.PackageMaterialCheckConverter;
import cn.com.pinai.center.mapper.PackageMaterialCheckMapper;
import cn.com.pinai.center.repository.PackageMaterialCheckRepository;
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

/**
 * @author linpl
 */
@Repository
public class PackageMaterialCheckRepositoryImpl
        extends ServiceImpl<PackageMaterialCheckMapper, PackageMaterialCheckDO>
        implements PackageMaterialCheckRepository {

    @Resource
    private PackageMaterialCheckConverter packageMaterialCheckConverter;

    @Override
    public void add(PackageMaterialCheckEntity packageMaterialCheckEntity) {
        PackageMaterialCheckDO packageMaterialCheckDO = packageMaterialCheckConverter.entityToDo(packageMaterialCheckEntity);
        super.save(packageMaterialCheckDO);
    }

    @Override
    public void edit(PackageMaterialCheckEntity packageMaterialCheckEntity) {
        LambdaUpdateWrapper<PackageMaterialCheckDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PackageMaterialCheckDO::getSerialNumber, packageMaterialCheckEntity.getSerialNumber());
        updateWrapper.set(PackageMaterialCheckDO::getInnerBoxLabel, packageMaterialCheckEntity.getInnerBoxLabel());
        updateWrapper.set(PackageMaterialCheckDO::getOuterBoxLabel, packageMaterialCheckEntity.getOuterBoxLabel());
        super.update(updateWrapper);
    }

    @Override
    public void delete(String serialNumber) {
        LambdaQueryWrapper<PackageMaterialCheckDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PackageMaterialCheckDO::getSerialNumber, serialNumber);
        super.remove(queryWrapper);
    }

    @Override
    public PageResult<PackageMaterialCheckEntity> pageQuery(PackageMaterialCheckQueryEntity packageMaterialCheckQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PackageMaterialCheckDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(packageMaterialCheckQueryEntity);
        queryWrapper.orderByDesc(PackageMaterialCheckDO::getCreateTime);
        Page<PackageMaterialCheckDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<PackageMaterialCheckDO> pageResult = super.page(page, queryWrapper);
        return packageMaterialCheckConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public PackageMaterialCheckEntity getOne(String serialNumber, String innerBoxLabel) {
        LambdaQueryWrapper<PackageMaterialCheckDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(PackageMaterialCheckDO::getSerialNumber, serialNumber);
        queryWrapper.eq(PackageMaterialCheckDO::getInnerBoxLabel, innerBoxLabel);
        return packageMaterialCheckConverter.doToEntity(super.getOne(queryWrapper));
    }

}
