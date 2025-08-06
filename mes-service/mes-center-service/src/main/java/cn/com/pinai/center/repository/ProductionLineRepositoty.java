package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.ProductionLineQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ProductionLineRepositoty {

    PageResult<ProductionLineEntity> pageQuery(ProductionLineQueryEntity entity, PageQueryEntity pageQueryEntity);

    boolean delete(String productionLineId);

    void edit(ProductionLineEntity entity);

    void add(ProductionLineEntity entity);

    List<ProductionLineEntity> allProductionLine();

    List<ProductionLineEntity> listByMachineTypeId(String machineTypeId);

    ProductionLineEntity getReviewEntityByProductionLinId(String productionLineId);

    ProductionLineEntity getEntityByProductionLinId(String productionLineId);

    Boolean getResultByMachineTypeId(String machineTypeId);

    boolean editStatus(Integer status, String productionLineId);

    boolean review(String identifyingId);

    boolean againstReview(String identifyingId);

    ProductionLineEntity getOneByName(String name);
}
