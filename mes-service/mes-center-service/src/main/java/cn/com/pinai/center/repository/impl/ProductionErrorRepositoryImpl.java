package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ProductionErrorDO;
import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.center.converter.ProductionErrorConverter;
import cn.com.pinai.center.mapper.ProductionErrorMapper;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
* <p>
    * 生产异常原因表 数据操作层
    * </p>
*
* @author linpl
* @since 2022-04-21 14:53:46
*/
@Repository
public class ProductionErrorRepositoryImpl  extends ServiceImpl<ProductionErrorMapper, ProductionErrorDO> implements
ProductionErrorRepository {

    @Resource
    private ProductionErrorConverter productionErrorConverter;

    @Override
    public boolean add(ProductionErrorEntity productionErrorEntity) {
        ProductionErrorDO productionErrorDO = productionErrorConverter.entityToDo
(productionErrorEntity);
        return super.save(productionErrorDO);
    }

    @Override
    public boolean edit(ProductionErrorEntity productionErrorEntity) {
        LambdaUpdateWrapper<ProductionErrorDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(ProductionErrorDO::getErrorCode,productionErrorEntity.getErrorCode());
        updateWrapper.set(ProductionErrorDO::getErrorReason,productionErrorEntity.getErrorReason());
        return super.update(new ProductionErrorDO(), updateWrapper);
    }

    @Override
    public PageResult<ProductionErrorEntity> pageQuery(ProductionErrorQueryEntity productionErrorQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productionErrorQueryEntity);
        queryWrapper.orderByDesc(ProductionErrorDO::getCreateTime);
        Page<ProductionErrorDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return productionErrorConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProductionErrorEntity> list(ProductionErrorQueryEntity productionErrorQueryEntity) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productionErrorQueryEntity);
        return productionErrorConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public ProductionErrorEntity getOne(String errorCode) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionErrorDO::getErrorCode, errorCode);
        return productionErrorConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String errorCode) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionErrorDO::getErrorCode, errorCode);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean audit(String errorCode) {
        LambdaUpdateWrapper<ProductionErrorDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionErrorDO::getErrorCode, errorCode);
        updateWrapper.eq(ProductionErrorDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        updateWrapper.set(ProductionErrorDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(ProductionErrorDO::getCheckUser, TokenHelper.getUsername());
        updateWrapper.set(ProductionErrorDO::getCheckTime, new Date());
        return super.update(new ProductionErrorDO(), updateWrapper);
    }

    @Override
    public boolean cancelAudit(String errorCode) {
        LambdaUpdateWrapper<ProductionErrorDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionErrorDO::getErrorCode, errorCode);
        updateWrapper.eq(ProductionErrorDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(ProductionErrorDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        return super.update(new ProductionErrorDO(), updateWrapper);
    }

    @Override
    public ProductionErrorEntity getByEntity(ProductionErrorEntity productionErrorEntity) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionErrorDO::getErrorCode, productionErrorEntity.getErrorCode());
        return productionErrorConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ProductionErrorEntity getByCode(String errorCode) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionErrorDO::getErrorCode, errorCode);
        return productionErrorConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ProductionErrorEntity> queryErrorListByReason(String errorReason) {
        LambdaQueryWrapper<ProductionErrorDO> queryWrapper = Wrappers.lambdaQuery();
        if(StringUtils.isNotBlank(errorReason)){
            queryWrapper.like(ProductionErrorDO::getErrorReason, errorReason);
        }
        //只查询已审核的
        queryWrapper.eq(ProductionErrorDO::getStatus,1);
        return productionErrorConverter.dosToEntities(super.list(queryWrapper));
    }
}