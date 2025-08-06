package cn.com.pinai.center.relation;

import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailQueryEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderPlanEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.center.repository.ProductionOrderDetailRepository;
import cn.com.pinai.service.relation.RelationService;
import cn.com.pinai.service.relation.annotation.RelationHandler;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class OrderDetailService implements RelationService {

    @Resource
    private ProductionOrderDetailRepository productionOrderDetailRepository;

    @RelationHandler(RelationHandlerIdentifier.ORDER_DETAIL_PLAN)
    public List<ProductionOrderDetailEntity> getOrderDetail(ProductionOrderPlanEntity entity) {
        String orderIds = entity.getOrderIds();
        if (StrUtil.isBlank(orderIds)) {
            return Collections.emptyList();
        }
        JSONArray jsonArray = JSONUtil.parseArray(orderIds);
        String orderId = (String) jsonArray.get(0);
        List<ProductionOrderDetailEntity> detailEntities = productionOrderDetailRepository.orderDetailPlan(orderId);
        return detailEntities;
    }
}
