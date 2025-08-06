package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ProductionOrderCode;
import cn.com.pinai.center.repository.ProductionOrderRepository;
import cn.com.pinai.center.service.ProductionOrderDetailService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.relation.InjectRelation;
import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.ProductionOrderDetailRepository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 订单产品明细表 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-17 13:54:43
 */
@Service
public class ProductionOrderDetailServiceImpl implements ProductionOrderDetailService {

    @Resource
    private ProductionOrderDetailRepository productionOrderDetailRepository;

    @Resource
    private ProductionOrderRepository productionOrderRepository;


    @Override
    public void add(ProductionOrderDetailEntity productionOrderDetailEntity) {
        // TODO:校验重复、生成序列号
        productionOrderDetailRepository.add(productionOrderDetailEntity);
    }

    @Override
    public void edit(ProductionOrderDetailEntity productionOrderDetailEntity) {
        productionOrderDetailRepository.edit(productionOrderDetailEntity);
    }

    @Override
    public PageResult<ProductionOrderDetailEntity> pageQuery(ProductionOrderDetailQueryEntity productionOrderDetailQueryEntity, PageQueryEntity
            pageQueryEntity) {
        PageResult<ProductionOrderDetailEntity> pageResult = productionOrderDetailRepository.pageQuery(productionOrderDetailQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Integer getPassingNumber(String orderId, String equipmentId) {
        return getReportWorkingProcedureDetail(orderId,equipmentId).getOkQuantity();
    }

    /**
     * 获取报工工序详情
     * @param orderId
     * @param equipmentId
     * @return
     */
    @Override
    public ProductionOrderDetailEntity getReportWorkingProcedureDetail(String orderId, String equipmentId){
        ProductionOrderEntity orderEntity = productionOrderRepository.getEntityByOrderId(orderId);
        Assert.notNull(orderEntity, ProductionOrderCode.ORDER_IS_NULL, orderId);
        //工序列表
        List<ProcessEntity> workProcedureList = orderEntity.getProcessDetails().getProcessList();
        ProcessEntity processEntity = null;
        for (ProcessEntity procedure : workProcedureList) {
            if (CollUtil.isNotEmpty(procedure.getEquipmentList())) {
                for (ProcessEquipmentEntity equipmentEntity : procedure.getEquipmentList()) {
                    if (equipmentEntity.getEquipmentCode().equals(equipmentId)) {
                        processEntity = procedure;
                        break;
                    }
                }
            }
        }
        Assert.notNull(processEntity, ProductionOrderCode.MACHINE_POSITIONING_PROCESS_ERROR, equipmentId);
        ProductionOrderDetailEntity detailEntity = productionOrderDetailRepository.getProcessOkNumber(orderId, processEntity.getWorkProcessCode());
        Assert.notNull(processEntity, ProductionOrderCode.ORDER_DETAIL_ERROR, orderId, processEntity.getWorkProcessCode());
        return detailEntity;
    }

    @Override
    public Integer getPassingNumById(String id) {
        return productionOrderDetailRepository.getPassingNumById(id);
    }
}