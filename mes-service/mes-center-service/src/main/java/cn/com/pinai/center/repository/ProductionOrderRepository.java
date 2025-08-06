package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.PageResult;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

public interface ProductionOrderRepository {

    ProductionOrderEntity getEntityByOrderId(String orderId, String parentOrderId);

    ProductionOrderEntity getEntityByOrderId(String orderId);

    @Mappings({
            @Mapping(source = "orderId",target = "orderIds")
    })
    ProductionOrderPlanEntity getPlanEntityByOrderId(String orderId);

    boolean add(ProductionOrderEntity entity);

    boolean edit(ProductionOrderEntity entity);

    boolean editStatus(Integer status,String productionOrderId);

    boolean delete(String orderId);

    PageResult<ProductionOrderEntity> pageQuery(ProductionOrderQueryEntity entity);

    List<ProductionOrderEntity> list(ProductionOrderQueryEntity orderQueryEntity);

    boolean againstReview(String identifyingId);

    boolean review(String identifyingId);

    boolean increFinishNum(String orderId, int finishNum);

    boolean decreFinishNum(String orderId, int finishNum);

    boolean close(String orderId);

    List<ProductionOrderEntity> listByMaterialCode(String materialCode);

    boolean editProcessDetails(ProcessRouteDetailsEntity processRouteDetails, String productionOrderId);

    List<ProductionOrderEntity> allOrderId();

    List<ProductionOrderEntity> getAllOrderId(String orderId);
}
