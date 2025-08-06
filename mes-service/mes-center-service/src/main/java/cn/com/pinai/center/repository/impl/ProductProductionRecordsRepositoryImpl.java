package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ProductProductionRecordsDO;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsEntity;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsQueryEntity;
import cn.com.pinai.center.converter.ProductProductionRecordsConverter;
import cn.com.pinai.center.mapper.ProductProductionRecordsMapper;
import cn.com.pinai.center.repository.ProductProductionRecordsRepository;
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
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 产品生产记录表 数据操作层
 * </p>
 *
 * @author qek
 * @since 2022-03-15 14:23:26
 */
@Repository
public class ProductProductionRecordsRepositoryImpl extends ServiceImpl<ProductProductionRecordsMapper, ProductProductionRecordsDO> implements
        ProductProductionRecordsRepository {

    @Resource
    private ProductProductionRecordsConverter productProductionRecordsConverter;

    @Override
    public boolean add(ProductProductionRecordsEntity productProductionRecordsEntity) {
        productProductionRecordsEntity.setStartTime(new Date());
        productProductionRecordsEntity.setUnbindSign(Boolean.FALSE);
        ProductProductionRecordsDO productProductionRecordsDO = productProductionRecordsConverter.entityToDo(productProductionRecordsEntity);
        return super.save(productProductionRecordsDO);
    }

    @Override
    public boolean edit(ProductProductionRecordsEntity productProductionRecordsEntity) {
        LambdaUpdateWrapper<ProductProductionRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new ProductProductionRecordsDO(), updateWrapper);
    }

    @Override
    public PageResult<ProductProductionRecordsEntity> pageQuery(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity,
                                                                PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProductProductionRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productProductionRecordsQueryEntity);
        Page<ProductProductionRecordsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return productProductionRecordsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProductProductionRecordsEntity> list(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity) {
        LambdaQueryWrapper<ProductProductionRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productProductionRecordsQueryEntity);
        return productProductionRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Long count(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity) {
        LambdaQueryWrapper<ProductProductionRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productProductionRecordsQueryEntity);
        return super.count(queryWrapper);
    }

    @Override
    public ProductProductionRecordsEntity getOne(String materialProductCode) {
        LambdaQueryWrapper<ProductProductionRecordsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductProductionRecordsDO::getMaterialProductCode, materialProductCode);
        queryWrapper.eq(ProductProductionRecordsDO::getUnbindSign,Boolean.FALSE);
        return productProductionRecordsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String materialProductCode) {
        LambdaQueryWrapper<ProductProductionRecordsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductProductionRecordsDO::getMaterialProductCode, materialProductCode);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean updateUnbindSign(String materialProductionCode) {
        LambdaUpdateWrapper<ProductProductionRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductProductionRecordsDO::getMaterialProductCode, materialProductionCode);
        updateWrapper.set(ProductProductionRecordsDO::getUnbindSign, Boolean.TRUE);
        return super.update(updateWrapper);
    }

    @Override
    public boolean updateUnbindSignBatch(List<String> collect) {
        LambdaUpdateWrapper<ProductProductionRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.in(ProductProductionRecordsDO::getMaterialProductCode, collect);
        updateWrapper.set(ProductProductionRecordsDO::getUnbindSign, Boolean.TRUE);
        return super.update(updateWrapper);
    }
}