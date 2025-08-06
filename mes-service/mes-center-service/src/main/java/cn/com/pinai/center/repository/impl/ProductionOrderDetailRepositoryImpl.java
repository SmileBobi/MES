package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ProductionOrderDetailDO;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailQueryEntity;
import cn.com.pinai.center.converter.ProductionOrderDetailConverter;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.mapper.ProductionOrderDetailMapper;
import cn.com.pinai.center.repository.ProductionOrderDetailRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 订单产品明细表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
@Repository
public class ProductionOrderDetailRepositoryImpl extends ServiceImpl<ProductionOrderDetailMapper, ProductionOrderDetailDO> implements ProductionOrderDetailRepository {

    @Override
    public boolean delete(String orderId) {
        LambdaQueryWrapper<ProductionOrderDetailDO> queryWrapper = Wrappers.lambdaQuery(ProductionOrderDetailDO.class);
        queryWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        return super.remove(queryWrapper);
    }

    @Resource
    private ProductionOrderDetailConverter productionOrderDetailConverter;

    @Override
    public boolean add(ProductionOrderDetailEntity productionOrderDetailEntity) {
        ProductionOrderDetailDO productionOrderDetailDO = productionOrderDetailConverter.entityToDo
                (productionOrderDetailEntity);
        return super.save(productionOrderDetailDO);
    }

    @Override
    public boolean edit(ProductionOrderDetailEntity productionOrderDetailEntity) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<ProductionOrderDetailEntity> pageQuery(ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProductionOrderDetailDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productionOrderDetailQueryEntity);
        queryWrapper.and((wrapper)->{
            wrapper.eq(ProductionOrderDetailDO::getWorkReport,Boolean.TRUE).or().eq(ProductionOrderDetailDO::getWorkReportNonScan, NonScanRepostEnum.NEED_NON_SCAN_REPORT.getCode());
        });
//        queryWrapper.eq(ProductionOrderDetailDO::getWorkReport,Boolean.TRUE);
        queryWrapper.orderByDesc(ProductionOrderDetailDO::getOrderId);
        queryWrapper.orderByDesc(ProductionOrderDetailDO::getProcedureCode);
        Page<ProductionOrderDetailDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return productionOrderDetailConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProductionOrderDetailEntity> list(ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity) {
        LambdaQueryWrapper<ProductionOrderDetailDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productionOrderDetailQueryEntity);
        return productionOrderDetailConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean saveBatch(List<ProductionOrderDetailEntity> orderDetailEntities) {
        return super.saveBatch(productionOrderDetailConverter.entitiesToDos(orderDetailEntities));
    }

    @Override
    public ProductionOrderDetailEntity getDetailByOrderIdAndProcessCode(String orderId, String processCode) {
        LambdaQueryWrapper<ProductionOrderDetailDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        queryWrapper.eq(ProductionOrderDetailDO::getProcedureCode, processCode);
        return productionOrderDetailConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean increOkQty(String orderId, String processCode, int finishNum) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        updateWrapper.eq(ProductionOrderDetailDO::getProcedureCode, processCode);
        ProductionOrderDetailDO record = super.getOne(updateWrapper);
        if (record == null) {
            return false;
        }
        //updateWrapper.last("and ok_quantity + ng_quantity < planned_quantity");
        // 更新逻辑
        record.setOkQuantity(record.getOkQuantity() + finishNum);
        return super.updateById(record);
    }

    @Override
    public boolean increNgQty(String orderId, String processCode, int finishNum) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        updateWrapper.eq(ProductionOrderDetailDO::getProcedureCode, processCode);
        //updateWrapper.last("and ok_quantity + ng_quantity < planned_quantity");
        updateWrapper.setSql("ng_quantity = ng_quantity + " + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public boolean decreOkQty(String orderId, String processCode, int qty) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        updateWrapper.eq(ProductionOrderDetailDO::getProcedureCode, processCode);
        updateWrapper.gt(ProductionOrderDetailDO::getOkQuantity, 0);
        updateWrapper.setSql("ok_quantity = ok_quantity - " + qty);
        return super.update(updateWrapper);
    }

    @Override
    public boolean decreNgQty(String orderId, String processCode, int qty) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        updateWrapper.eq(ProductionOrderDetailDO::getProcedureCode, processCode);
        updateWrapper.gt(ProductionOrderDetailDO::getNgQuantity, 0);
        updateWrapper.setSql("ng_quantity = ng_quantity - " + qty);
        return super.update(updateWrapper);
    }

    @Override
    public ProductionOrderDetailEntity getProcessOkNumber(String orderId, String workProcessCode) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> wrapper = Wrappers.lambdaUpdate(ProductionOrderDetailDO.class);
        wrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        wrapper.eq(ProductionOrderDetailDO::getProcedureCode, workProcessCode);
        return productionOrderDetailConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public List<ProductionOrderDetailEntity> orderDetailPlan(String orderId) {
        LambdaQueryWrapper<ProductionOrderDetailDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        queryWrapper.orderByDesc(ProductionOrderDetailDO::getProcedureCode);
        return productionOrderDetailConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Integer getPassingNumById(String id) {
        return super.getById(id).getOkQuantity();
    }

    @Override
    public boolean delById(Long id) {
        return super.removeById(id);
    }

    @Override
    public boolean decreOkQtyBatch(String orderId, List<String> procedureCodeList, int size) {
        LambdaUpdateWrapper<ProductionOrderDetailDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionOrderDetailDO::getOrderId, orderId);
        updateWrapper.in(ProductionOrderDetailDO::getProcedureCode, procedureCodeList);
        updateWrapper.gt(ProductionOrderDetailDO::getOkQuantity, 0);
        updateWrapper.setSql("ok_quantity = ok_quantity - " + size);
        return super.update(updateWrapper);

    }
}