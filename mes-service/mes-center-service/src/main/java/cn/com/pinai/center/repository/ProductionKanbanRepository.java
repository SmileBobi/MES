package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProductionKanbanEntity;
import cn.com.pinai.center.bean.entity.ProductionKanbanQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* 生产看板配置表 数据操作层
* </p>
*
* @author linpl
* @since 2022-03-15 14:35:24
*/
public interface ProductionKanbanRepository {

    boolean add(ProductionKanbanEntity productionKanbanEntity);

    boolean edit(ProductionKanbanEntity productionKanbanEntity);

    ProductionKanbanEntity detail(String kanbanId);

    PageResult<ProductionKanbanEntity> pageQuery(ProductionKanbanQueryEntity productionKanbanQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProductionKanbanEntity> list(ProductionKanbanQueryEntity productionKanbanQueryEntity);
}