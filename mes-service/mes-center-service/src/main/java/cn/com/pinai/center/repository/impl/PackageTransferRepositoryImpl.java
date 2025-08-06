package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PackageTransferDO;
import cn.com.pinai.center.bean.entity.PackageTransferEntity;
import cn.com.pinai.center.bean.entity.PackageTransferQueryEntity;
import cn.com.pinai.center.converter.PackageTransferConverter;
import cn.com.pinai.center.mapper.PackageTransferMapper;
import cn.com.pinai.center.repository.PackageTransferRepository;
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
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
@Repository
public class PackageTransferRepositoryImpl extends ServiceImpl<PackageTransferMapper, PackageTransferDO> implements
        PackageTransferRepository {

    @Resource
    private PackageTransferConverter packageTransferConverter;

    @Override
    public boolean add(PackageTransferEntity packageTransferEntity) {
        PackageTransferDO packageTransferDO = packageTransferConverter.entityToDo(packageTransferEntity);
        return super.save(packageTransferDO);
    }

    @Override
    public boolean edit(PackageTransferEntity packageTransferEntity) {
        LambdaUpdateWrapper<PackageTransferDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PackageTransferDO::getTransferCode, packageTransferEntity.getTransferCode());
        updateWrapper.set(PackageTransferDO::getMaterialProductionCode, packageTransferEntity.getMaterialProductionCode());
        updateWrapper.set(PackageTransferDO::getNewPackage, packageTransferEntity.getNewPackage());
        updateWrapper.set(PackageTransferDO::getOldPackage, packageTransferEntity.getOldPackage());
        updateWrapper.set(PackageTransferDO::getNewMaterialCode, packageTransferEntity.getNewMaterialCode());
        updateWrapper.set(PackageTransferDO::getOldMaterialCode, packageTransferEntity.getOldMaterialCode());
        updateWrapper.set(PackageTransferDO::getOrderId, packageTransferEntity.getOrderId());
        return super.update(new PackageTransferDO(), updateWrapper);
    }

    @Override
    public PageResult<PackageTransferEntity> pageQuery(PackageTransferQueryEntity packageTransferQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PackageTransferDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(packageTransferQueryEntity);
        queryWrapper.orderByDesc(PackageTransferDO::getCreateTime);
        Page<PackageTransferDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return packageTransferConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<PackageTransferEntity> list(PackageTransferQueryEntity packageTransferQueryEntity) {
        LambdaQueryWrapper<PackageTransferDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(packageTransferQueryEntity);
        return packageTransferConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(String transferCode) {
        LambdaQueryWrapper<PackageTransferDO> queryWrapper = Wrappers.lambdaQuery(new PackageTransferDO());
        queryWrapper.eq(PackageTransferDO::getTransferCode, transferCode);
        return super.remove(queryWrapper);
    }

    @Override
    public PackageTransferEntity getEntityByTransferCode(String transferCode) {
        LambdaQueryWrapper<PackageTransferDO> queryWrapper = Wrappers.lambdaQuery(new PackageTransferDO());
        queryWrapper.eq(PackageTransferDO::getTransferCode, transferCode);
        return packageTransferConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateStatus(String identifyingId, Integer status) {
        LambdaUpdateWrapper<PackageTransferDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PackageTransferDO::getTransferCode, identifyingId);
        updateWrapper.set(PackageTransferDO::getStatus, status);
        return super.update(new PackageTransferDO(), updateWrapper);
    }
}