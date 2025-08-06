package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.service.ProductionKanbanService;
import cn.com.pinai.center.bean.entity.ProductionKanbanEntity;
import cn.com.pinai.center.bean.entity.ProductionKanbanQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.ProductionKanbanRepository;
import javax.annotation.Resource;

/**
* <p>
* 生产看板配置表 服务实现类
* </p>
*
* @author linpl
* @since 2022-03-15 14:35:24
*/
@Service
public class ProductionKanbanServiceImpl implements ProductionKanbanService {

    @Resource
    private ProductionKanbanRepository productionKanbanRepository;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(ProductionKanbanEntity productionKanbanEntity) {
        // 生成序列号
        productionKanbanEntity.setKanbanId(idGenerator.generatorKanbanId());
        productionKanbanRepository.add(productionKanbanEntity);
    }

    @Override
    public void edit(ProductionKanbanEntity productionKanbanEntity) {
        productionKanbanRepository.edit(productionKanbanEntity);
    }

    @Override
    public ProductionKanbanEntity detail(String kanbanId) {
        ProductionKanbanEntity productionKanbanEntity = productionKanbanRepository.detail(kanbanId);
        InjectRelation.inject(productionKanbanEntity);
        return productionKanbanEntity;
    }

    @Override
    public PageResult<ProductionKanbanEntity> pageQuery(ProductionKanbanQueryEntity productionKanbanQueryEntity, PageQueryEntity
    pageQueryEntity) {
        PageResult<ProductionKanbanEntity> pageResult = productionKanbanRepository.pageQuery(productionKanbanQueryEntity, pageQueryEntity);
        InjectRelation.injectOn(pageResult, ProductionKanbanEntity::getCreateUserNickname);
        return pageResult;
    }

}