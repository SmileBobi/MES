package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderImportEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderPlanEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface ProductionLineOrderServiceI {

    Response importSave(ProductionOrderImportEntity entity);

    PageResult<ProductionOrderEntity> pageQuery(ProductionOrderQueryEntity entity);

    void delete(String orderId);

    ProductionOrderPlanEntity orderDetailPlan(String orderId);

    List<ProductionOrderEntity> allOrderId();

    ProductionOrderEntity getEntityByOrderId(String orderId);

    List<ProductionOrderEntity> getAllOrderId(String orderId);
}
