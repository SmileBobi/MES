package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.entity.ProcessEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailEntity;
import cn.com.pinai.center.bean.entity.ProductionOrderDetailQueryEntity;
import cn.com.pinai.center.bean.api.resp.ProductionOrderDetailOutput;
import cn.com.pinai.center.bean.api.req.ProductionOrderDetailAddReq;
import cn.com.pinai.center.bean.api.req.ProductionOrderDetailEditReq;
import cn.com.pinai.center.bean.dataobject.ProductionOrderDetailDO;
import cn.com.pinai.center.bean.api.req.ProductionOrderDetailPageQueryReq;
import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;


@Mapper(componentModel = "spring")
public interface ProductionOrderDetailConverter extends EntityDoConverter<ProductionOrderDetailEntity, ProductionOrderDetailDO>,
        EntityOutConverter<ProductionOrderDetailEntity, ProductionOrderDetailOutput> {

    @Override
    @Mappings({
            @Mapping(target = "percent", expression = "java(productionOrderDetailEntity.getPercent())")
    })
    ProductionOrderDetailOutput entityToOut(ProductionOrderDetailEntity productionOrderDetailEntity);

    ProductionOrderDetailEntity productionOrderDetailDOAddToEntity(ProductionOrderDetailAddReq productionOrderDetailAddReq);

    ProductionOrderDetailEntity productionOrderDetailDOEditToEntity(ProductionOrderDetailEditReq productionOrderDetailEditReq);

    ProductionOrderDetailQueryEntity productionOrderDetailDOQueryToEntity(ProductionOrderDetailPageQueryReq productionOrderDetailPageQueryReq);

    @Mappings({
            @Mapping(target = "procedureCode", source = "processEntity.workProcessCode"),
            @Mapping(target = "procedureName", source = "processEntity.workProcessName"),
            @Mapping(target = "materialCode", source = "entity.materialCode"),
            @Mapping(target = "orderId", source = "entity.orderId"),
            @Mapping(target = "plannedQuantity", source = "entity.plannedQuantity"),
            @Mapping(target = "workReport", source = "processEntity.workReport"),
            @Mapping(target = "workReportNonScan", source = "processEntity.workReportNonScan"),
    })
    ProductionOrderDetailEntity processEntityToDetailEntity(ProcessEntity processEntity, ProductionOrderEntity entity);
}