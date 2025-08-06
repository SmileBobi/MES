package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProductionKanbanEntity;
import cn.com.pinai.center.bean.entity.ProductionKanbanQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* <p>
* 生产看板配置表 服务类
* </p>
*
* @author linpl
* @since 2022-03-15 14:35:24
*/
public interface ProductionKanbanService  {
    void add(ProductionKanbanEntity productionKanbanEntity);

    void edit(ProductionKanbanEntity productionKanbanEntity);

    ProductionKanbanEntity detail(String kanbanId);

    PageResult<ProductionKanbanEntity> pageQuery(ProductionKanbanQueryEntity productionKanbanQueryEntity, PageQueryEntity
            pageQueryEntity);
}
