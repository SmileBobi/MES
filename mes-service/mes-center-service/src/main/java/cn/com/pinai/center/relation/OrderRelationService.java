package cn.com.pinai.center.relation;

import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderQueryEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.center.repository.ProductionOrderRepository;
import cn.com.pinai.service.relation.RelationService;
import cn.com.pinai.service.relation.annotation.RelationHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
public class OrderRelationService implements RelationService {

    @Resource
    private ProductionOrderRepository productionOrderRepository;

    @RelationHandler(RelationHandlerIdentifier.ORDER_INFO)
    public List<ProductionOrderEntity> getOrderInfo(ProductionOrderQueryEntity productionOrderQueryEntity) {
        return productionOrderRepository.list(productionOrderQueryEntity);
    }

}
