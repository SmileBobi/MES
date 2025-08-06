package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.enums.OrderCloseStatusEnum;
import cn.com.pinai.center.enums.ProductionOrderResponseCode;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.ProductionLineOrderServiceI;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.constant.OrderTypeEnum;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.relation.InjectRelation;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 生产订单服务
 *
 * @author pinai
 * @date 2022/01/15
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.PRODUCTION_ORDER)
@Slf4j
public class ProductionOrderServiceImpl implements ProductionLineOrderServiceI, BatchHandler<ProductionOrderEntity> {

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private ProductionOrderRepository productionOrderRepository;

    @Resource
    private ProcessRouteRepository processRouteRepository;

    @Resource
    private ProductionOrderDetailRepository productionOrderDetailRepository;

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Response importSave(ProductionOrderImportEntity entity) {
        String materialCode = entity.getMaterialCode();
        String orderId = entity.getOrderId();
        String parentOrderId = entity.getParentOrderId();
        String machineTypeId = entity.getMachineTypeId();
        try {
            //物料信息信息
            MaterialEntity materialEntity = materialRepository.getMaterialByMaterialCode(materialCode);
            Assert.notNull(materialEntity, ProductionOrderResponseCode.MATERIAL_IS_NULL, materialCode);
            //物料审核状态
            Assert.isFalse(materialEntity.getBillState().equals(ReviewStatusEnum.FAIL.getStatus()), ProductionOrderResponseCode.MATERIAL_STATUS_FAIL, materialCode);
            //机种信息
            MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeName(machineTypeId);
            Assert.notNull(machineTypeEntity, ProductionOrderResponseCode.MACHINE_TYPE_IS_NULL, machineTypeId);
            //机种审核状态
            Assert.isFalse(machineTypeEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), ProductionOrderResponseCode.MACHINE_TYPE_STATUS_FAIL, machineTypeId);
            //获取审核后的工艺详情
            ProcessRouteDetailsEntity routeDetailsEntity = processRouteRepository.getDetailsByMaterialCode(materialCode);

            Assert.notNull(routeDetailsEntity, ProductionOrderResponseCode.PROCESS_ROUTE_IS_NULL, materialCode);

            //clone：生产订单报工只保存报工的工序、单独处理
            ProcessRouteDetailsEntity report = ObjectUtil.clone(routeDetailsEntity);
            report.getProcessList().removeIf(item -> item.getWorkReport().equals(Boolean.FALSE) && item.getWorkReportNonScan().equals(NonScanRepostEnum.NOT_NEED_NON_SCAN_REPORT.getCode()));
            entity.setProcessDetails(report);

            entity.setMaterialName(materialEntity.getName());
            entity.setProcessRouteCode(routeDetailsEntity.getProcessRouteCode());
            entity.setMachineTypeName(machineTypeEntity.getName());
            entity.setMachineTypeId(machineTypeEntity.getMachineTypeId());
            Integer importType = entity.getImportType();
            //产品订单信息
            ProductionOrderEntity orderEntity = productionOrderRepository.getEntityByOrderId(orderId, parentOrderId);
            //覆盖:不存在直接添加.如果存在是审核状态不可修改(错误返回)/直接添加,返回错误信息 否则修改
            //追加：存在原数据直接略过、不存在直接添加
            if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
                if (ObjectUtil.isNull(orderEntity)) {
                    //保存订单明细
                    productionOrderDetailRepository.saveBatch(this.orderDetailConverter(entity, routeDetailsEntity.getProcessList()));
                    productionOrderRepository.add(entity);
                } else if (!orderEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus())) {
                    //删除明细
                    productionOrderDetailRepository.delete(orderId);
                    //保存订单明细
                    productionOrderDetailRepository.saveBatch(this.orderDetailConverter(entity, routeDetailsEntity.getProcessList()));
                    productionOrderRepository.edit(entity);
                } else {
                    return Response.fail(ProductionOrderResponseCode.ORDER_STATUS_SUCCESS, orderId);
                }
            } else if (importType.equals(ImportTypeEnum.APPEND.getType())) {
                Assert.isNull(orderEntity, ProductionOrderResponseCode.ORDER_IS_NOT_NULL, orderId);
                productionOrderDetailRepository.saveBatch(this.orderDetailConverter(entity, routeDetailsEntity.getProcessList()));
                productionOrderRepository.add(entity);
            }
        } catch (Exception e) {
            return Response.fail(ProductionOrderResponseCode.ERROR, e.getMessage());
        }
        return Response.OK_VOID;
    }

    @Override
    public PageResult<ProductionOrderEntity> pageQuery(ProductionOrderQueryEntity entity) {
        PageResult<ProductionOrderEntity> pageResult = productionOrderRepository.pageQuery(entity);
        for (ProductionOrderEntity orderEntity : pageResult.getData()) {
            orderEntity.setOrderTypeDesc(OrderTypeEnum.getDescByType(orderEntity.getOrderType()));
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(String orderId) {
        productionOrderRepository.delete(orderId);
        productionOrderDetailRepository.delete(orderId);
    }

    @Override
    public ProductionOrderPlanEntity orderDetailPlan(String orderId) {
        return productionOrderRepository.getPlanEntityByOrderId(orderId);
    }

    @Override
    public ProductionOrderEntity checkEntityExist(String identifyingId) {
        ProductionOrderEntity entity = productionOrderRepository.getEntityByOrderId(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        return entity;
    }

    @Override
    public void batchReviewHandler(ProductionOrderEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        //TODO:其他校验
        Assert.isTrue(productionOrderRepository.review(identifyingId), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchAgainstReviewHandler(ProductionOrderEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isFalse(CollUtil.isNotEmpty(materialProductRepository.getProductionEntityListByOrderId(identifyingId)), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_REPORT, identifyingId);
        Assert.isTrue(productionOrderRepository.againstReview(identifyingId), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchOrderCloseHandler(ProductionOrderEntity entity, String identifyingId) {
        Assert.isFalse(entity.getCloseStatus().equals(OrderCloseStatusEnum.MANUAL.getStatus()), BatchHandleResponseCode.ORDER_CLOSE_ALREADY_MANUAL, identifyingId);
        Assert.isTrue(productionOrderRepository.close(identifyingId), BatchHandleResponseCode.ORDER_CLOSE_ERROR, identifyingId);
    }

    private List<ProductionOrderDetailEntity> orderDetailConverter(ProductionOrderImportEntity orderImportEntity, List<ProcessEntity> processList) {
        List<ProductionOrderDetailEntity> detailEntities = new ArrayList<>();
        for (ProcessEntity processEntity : processList) {
            ProductionOrderDetailEntity entity = new ProductionOrderDetailEntity();
            entity.setOrderId(orderImportEntity.getOrderId());
            entity.setMaterialCode(orderImportEntity.getMaterialCode());
            //增加了放宽量字段后，订单明细表(t_production_order_detail)中生成数据时，planned_quantity字段的值改为计划量+放宽量
            entity.setPlannedQuantity(orderImportEntity.getPlannedQuantity() + orderImportEntity.getRelaxationQuantity());
            entity.setProcedureCode(processEntity.getWorkProcessCode());
            entity.setProcedureName(processEntity.getWorkProcessName());
            entity.setWorkReport(processEntity.getWorkReport());
            entity.setWorkReportNonScan(processEntity.getWorkReportNonScan());
            detailEntities.add(entity);
        }
        return detailEntities;
    }

    @Override
    public List<ProductionOrderEntity> allOrderId() {
        return productionOrderRepository.allOrderId();
    }

    @Override
    public ProductionOrderEntity getEntityByOrderId(String orderId) {
        return productionOrderRepository.getEntityByOrderId(orderId);
    }

    @Override
    public List<ProductionOrderEntity> getAllOrderId(String orderId) {
        return productionOrderRepository.getAllOrderId(orderId);
    }
}
