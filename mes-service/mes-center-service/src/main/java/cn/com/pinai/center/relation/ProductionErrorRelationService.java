package cn.com.pinai.center.relation;

import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.center.repository.ProductionErrorRepository;
import cn.com.pinai.service.relation.RelationService;
import cn.com.pinai.service.relation.annotation.RelationHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
public class ProductionErrorRelationService implements RelationService {

    @Resource
    private ProductionErrorRepository productionErrorRepository;

    @RelationHandler(RelationHandlerIdentifier.PRODUCE_ERROR_INFO)
    public List<ProductionErrorEntity> getProduceErrorInfo(ProductionErrorQueryEntity productionErrorQueryEntity) {
        return productionErrorRepository.list(productionErrorQueryEntity);
    }

}
