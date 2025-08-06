package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FactoryDo;
import cn.com.pinai.center.bean.dataobject.ProductionOrderDO;
import cn.com.pinai.center.bean.entity.ProcessRouteDetailsEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderPlanEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderQueryEntity;
import cn.com.pinai.center.converter.ProductionLineOrderConverter;
import cn.com.pinai.center.enums.OrderCloseStatusEnum;
import cn.com.pinai.center.mapper.ProductionOrderMapper;
import cn.com.pinai.center.repository.ProductionOrderRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class ProductionOrderRepositoryImpl extends ServiceImpl<ProductionOrderMapper, ProductionOrderDO> implements ProductionOrderRepository {

    @Resource
    private ProductionOrderMapper orderMapper;

    @Resource
    private ProductionLineOrderConverter orderConverter;

    @Override
    public ProductionOrderEntity getEntityByOrderId(String orderId, String parentOrderId) {
        LambdaQueryWrapper<ProductionOrderDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionOrderDO::getOrderId, orderId);
        queryWrapper.eq(ProductionOrderDO::getParentOrderId, parentOrderId);
        return orderConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ProductionOrderEntity getEntityByOrderId(String orderId) {
        LambdaQueryWrapper<ProductionOrderDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionOrderDO::getOrderId, orderId);
        return orderConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ProductionOrderPlanEntity getPlanEntityByOrderId(String orderId) {
        return orderMapper.getOrderPlanEntityByOrderId(orderId);
    }

    @Override
    public boolean add(ProductionOrderEntity entity) {
        ProductionOrderDO orderDO = orderConverter.entityToDo(entity);
        return super.save(orderDO);
    }

    @Override
    public boolean edit(ProductionOrderEntity entity) {
        ProductionOrderDO orderDO = orderConverter.entityToDo(entity);
        LambdaUpdateWrapper<ProductionOrderDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDO::getOrderId, orderDO.getOrderId());
        updateWrapper.eq(ProductionOrderDO::getParentOrderId, orderDO.getParentOrderId());
        updateWrapper.set(ProductionOrderDO::getCertificateTime, orderDO.getCertificateTime());
        updateWrapper.set(ProductionOrderDO::getMaterialCode, entity.getMaterialCode());
        updateWrapper.set(ProductionOrderDO::getMaterialName, entity.getMaterialName());
        updateWrapper.set(ProductionOrderDO::getWorkCenterName, entity.getWorkCenterName());
        updateWrapper.set(ProductionOrderDO::getPlannedQuantity, entity.getPlannedQuantity());
        updateWrapper.set(ProductionOrderDO::getUnit, entity.getUnit());
        updateWrapper.set(ProductionOrderDO::getProcessDetails, entity.getProcessDetails(),
                GlobalConstant.MYBATIS_CONSTANT.MAPPING);
        return super.update(updateWrapper);
    }

    @Override
    public boolean editStatus(Integer status, String productionOrderId) {
        LambdaUpdateWrapper<ProductionOrderDO> updateWrapper = Wrappers.lambdaUpdate(ProductionOrderDO.class);
        updateWrapper.set(ProductionOrderDO::getStatus, status);
        return this.commonEdit(updateWrapper, productionOrderId);
    }

    @Override
    public boolean editProcessDetails(ProcessRouteDetailsEntity processRouteDetails, String productionOrderId) {
        LambdaUpdateWrapper<ProductionOrderDO> updateWrapper = Wrappers.lambdaUpdate(ProductionOrderDO.class);
        updateWrapper.set(ProductionOrderDO::getProcessDetails, processRouteDetails,GlobalConstant.MYBATIS_CONSTANT.MAPPING);
        return this.commonEdit(updateWrapper, productionOrderId);
    }

    @Override
    public boolean delete(String orderId) {
        LambdaQueryWrapper<ProductionOrderDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ProductionOrderDO::getOrderId, orderId);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<ProductionOrderEntity> pageQuery(ProductionOrderQueryEntity entity) {
        LambdaQueryWrapper<ProductionOrderDO> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByDesc(ProductionOrderDO::getCreateTime);
        Page<ProductionOrderDO> page = new Page<>(entity.getPageIndex(), entity.getPageSize());
        return orderConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public List<ProductionOrderEntity> list(ProductionOrderQueryEntity orderQueryEntity) {
        LambdaQueryWrapper<ProductionOrderDO> wrapper = MybatisQueryHelper.buildQueryWrapper(orderQueryEntity);
        return orderConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public boolean againstReview(String identifyingId) {
        return this.editStatus(ReviewStatusEnum.FAIL.getStatus(), identifyingId);
    }

    @Override
    public boolean review(String identifyingId) {
        return this.editStatus(ReviewStatusEnum.SUCCEED.getStatus(), identifyingId);
    }

    @Override
    public boolean increFinishNum(String orderId, int finishNum) {
        LambdaUpdateWrapper<ProductionOrderDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDO::getOrderId, orderId);
        updateWrapper.set(ProductionOrderDO::getUpdateTime, new Date());
        updateWrapper.setSql("accomplish_quantity = accomplish_quantity + " + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public boolean decreFinishNum(String orderId, int finishNum) {
        LambdaUpdateWrapper<ProductionOrderDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDO::getOrderId, orderId);
        updateWrapper.set(ProductionOrderDO::getUpdateTime, new Date());
        updateWrapper.setSql("accomplish_quantity = accomplish_quantity - " + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public boolean close(String orderId) {
        LambdaUpdateWrapper<ProductionOrderDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDO::getOrderId, orderId);
        updateWrapper.set(ProductionOrderDO::getCloseStatus, OrderCloseStatusEnum.MANUAL.getStatus());
        return super.update(new ProductionOrderDO(), updateWrapper);
    }

    private boolean commonEdit(LambdaUpdateWrapper<ProductionOrderDO> updateWrapper, String productionOrderId) {
        updateWrapper.eq(ProductionOrderDO::getOrderId, productionOrderId);
        return super.update(new ProductionOrderDO(), updateWrapper);
    }

    @Override
    public List<ProductionOrderEntity> listByMaterialCode(String materialCode) {
        LambdaQueryWrapper<ProductionOrderDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionOrderDO::getMaterialCode, materialCode);
        return orderConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<ProductionOrderEntity> allOrderId() {
        LambdaQueryWrapper<ProductionOrderDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionOrderDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return orderConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<ProductionOrderEntity> getAllOrderId(String orderId) {
        LambdaQueryWrapper<ProductionOrderDO> queryWrapper = Wrappers.lambdaQuery();
        if(!StringUtils.isNullOrEmpty(orderId)){
            queryWrapper.like(ProductionOrderDO::getOrderId,orderId);
        }
        queryWrapper.eq(ProductionOrderDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return orderConverter.dosToEntities(super.list(queryWrapper));
    }
}
