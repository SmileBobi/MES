package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.ProductionLineQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ProductionLineServiceI {
    ProductionLineEntity add(ProductionLineEntity entity);

    void edit(ProductionLineEntity entity);

    void delete(String productionLineId);

    PageResult<ProductionLineEntity> pageQuery(ProductionLineQueryEntity entity, PageQueryEntity pageQueryEntity);

    List<ProductionLineEntity> allProductionLine();

    List<ProductionLineEntity> listAvailableByMachineType(String machineTypeId);

    ProductionLineEntity getOneByProductionLineId(String productionLineId);

    ProductionLineEntity getOneByName(String name);
}
