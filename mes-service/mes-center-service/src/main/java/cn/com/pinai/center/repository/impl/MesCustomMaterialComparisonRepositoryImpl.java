package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MesCustomMaterialComparisonDO;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonQueryEntity;
import cn.com.pinai.center.converter.MesCustomMaterialComparisonConverter;
import cn.com.pinai.center.mapper.MesCustomMaterialComparisonMapper;
import cn.com.pinai.center.repository.MesCustomMaterialComparisonRepository;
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
import java.text.ParseException;
import java.util.List;

/**
 * @author linpl
 */
@Repository
public class MesCustomMaterialComparisonRepositoryImpl
        extends ServiceImpl<MesCustomMaterialComparisonMapper, MesCustomMaterialComparisonDO>
        implements MesCustomMaterialComparisonRepository {

    @Resource
    private MesCustomMaterialComparisonConverter customMaterialComparisonConverter;

    @Override
    public void add(MesCustomMaterialComparisonEntity customMaterialComparisonEntity) {
        MesCustomMaterialComparisonDO customMaterialComparisonDO = customMaterialComparisonConverter.entityToDo(customMaterialComparisonEntity);
        super.save(customMaterialComparisonDO);
    }

    @Override
    public void edit(MesCustomMaterialComparisonEntity customMaterialComparisonEntity) {
        LambdaUpdateWrapper<MesCustomMaterialComparisonDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MesCustomMaterialComparisonDO::getSerialNumber, customMaterialComparisonEntity.getSerialNumber());
        updateWrapper.set(MesCustomMaterialComparisonDO::getCustomId, customMaterialComparisonEntity.getCustomId());
        updateWrapper.set(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, customMaterialComparisonEntity.getFactoryMaterialNumber());
        updateWrapper.set(MesCustomMaterialComparisonDO::getCustomMaterialNumber, customMaterialComparisonEntity.getCustomMaterialNumber());
        updateWrapper.set(MesCustomMaterialComparisonDO::getSpecification, customMaterialComparisonEntity.getSpecification());
        super.update(updateWrapper);
    }

    @Override
    public void delete(String serialNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getSerialNumber, serialNumber);
        super.remove(queryWrapper);
    }

    @Override
    public PageResult<MesCustomMaterialComparisonEntity> pageQuery(MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(customMaterialComparisonQueryEntity);
        queryWrapper.orderByDesc(MesCustomMaterialComparisonDO::getCreateTime);
        Page<MesCustomMaterialComparisonDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<MesCustomMaterialComparisonDO> pageResult = super.page(page, queryWrapper);
        return customMaterialComparisonConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<MesCustomMaterialComparisonEntity> list(MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(customMaterialComparisonQueryEntity);
        List<MesCustomMaterialComparisonDO> list = super.list(queryWrapper);
        return customMaterialComparisonConverter.dosToEntities(list);
    }

    @Override
    public MesCustomMaterialComparisonEntity getOne(String customId, String factoryMaterialNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        if (customId != null && customId != "") {
            queryWrapper.eq(MesCustomMaterialComparisonDO::getCustomId, customId);
        }
        queryWrapper.eq(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, factoryMaterialNumber);
        return customMaterialComparisonConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MesCustomMaterialComparisonEntity> getDetailByFactoryMaterialNumber(String factoryMaterialNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, factoryMaterialNumber);
        return customMaterialComparisonConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public MesCustomMaterialComparisonEntity getOne(String serialNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getSerialNumber, serialNumber);
        return customMaterialComparisonConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public MesCustomMaterialComparisonEntity getPackageNumberByMaterialCode(MesCustomMaterialComparisonEntity customMaterialComparisonEntity, String packageNumber) throws ParseException {
        LambdaUpdateWrapper<MesCustomMaterialComparisonDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, customMaterialComparisonEntity.getFactoryMaterialNumber());
        updateWrapper.set(MesCustomMaterialComparisonDO::getPrintNumber, packageNumber);
        super.update(updateWrapper);
        customMaterialComparisonEntity.setPrintNumber(packageNumber);
        return customMaterialComparisonEntity;
    }

    @Override
    public String getInfoByPrintNumber(String printNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.like(MesCustomMaterialComparisonDO::getPrintNumber, printNumber.substring(0, printNumber.length() - 4));
        MesCustomMaterialComparisonEntity entity = customMaterialComparisonConverter.doToEntity(super.getOne(queryWrapper));
        return entity == null ? "" : entity.getFactoryMaterialNumber();
    }

    @Override
    public MesCustomMaterialComparisonEntity getOneByPrintNumber(String printNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.like(MesCustomMaterialComparisonDO::getPrintNumber, printNumber.substring(0, printNumber.length() - 4));
        MesCustomMaterialComparisonEntity entity = customMaterialComparisonConverter.doToEntity(super.getOne(queryWrapper));
        return entity;
    }

    @Override
    public boolean CountByCustomId(String customId) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getCustomId, customId);
        return Math.toIntExact(super.count(queryWrapper)) > 0 ? true : false;
    }

    @Override
    public boolean CountByMaterialCode(String factoryMaterialNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, factoryMaterialNumber);
        return Math.toIntExact(super.count(queryWrapper)) > 0 ? true : false;
    }

    @Override
    public MesCustomMaterialComparisonEntity getOneByMaterialCode(String customId, String materialCode) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getCustomId, customId);
        queryWrapper.eq(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, materialCode);
        return customMaterialComparisonConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<MesCustomMaterialComparisonEntity> listByCustomMaterialNumber(String customMaterialNumber) {
        LambdaQueryWrapper<MesCustomMaterialComparisonDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MesCustomMaterialComparisonDO::getCustomMaterialNumber, customMaterialNumber);
        return customMaterialComparisonConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void updateByMaterialCode(String materialCode, String packageNumber, String customId) {
        LambdaUpdateWrapper<MesCustomMaterialComparisonDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MesCustomMaterialComparisonDO::getFactoryMaterialNumber, materialCode);
        updateWrapper.eq(MesCustomMaterialComparisonDO::getCustomId, customId);
        updateWrapper.set(MesCustomMaterialComparisonDO::getPrintNumber, packageNumber);
        super.update(updateWrapper);
    }
}
