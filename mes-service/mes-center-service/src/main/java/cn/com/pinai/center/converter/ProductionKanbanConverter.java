package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProductionKanbanAddReq;
import cn.com.pinai.center.bean.api.req.ProductionKanbanEditReq;
import cn.com.pinai.center.bean.api.req.ProductionKanbanPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionKanbanOutput;
import cn.com.pinai.center.bean.api.resp.ProductionLineTimeOutput;
import cn.com.pinai.center.bean.dataobject.ProductionKanbanDO;
import cn.com.pinai.center.bean.entity.ProductionKanbanEntity;
import cn.com.pinai.center.bean.entity.ProductionKanbanQueryEntity;
import cn.com.pinai.center.bean.entity.ProductionLineTimeEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductionKanbanConverter extends EntityDoConverter<ProductionKanbanEntity, ProductionKanbanDO>,
        EntityOutConverter<ProductionKanbanEntity, ProductionKanbanOutput> {

    @Override
    @Mappings({
            @Mapping(target = "equipmentYieldWarning",
                    expression = "java(cn.hutool.core.util.StrUtil.split(doObj.getEquipmentYieldWarning(), \",\"))"),
            @Mapping(target = "equipmentOutput",
                    expression = "java(cn.hutool.core.util.StrUtil.split(doObj.getEquipmentOutput(), \",\"))"),
            @Mapping(target = "equipmentNgTrend",
                    expression = "java(cn.hutool.core.util.StrUtil.split(doObj.getEquipmentNgTrend(), \",\"))"),
            @Mapping(target = "produceOutputTrend",
                    expression = "java(cn.hutool.core.util.StrUtil.split(doObj.getProduceOutputTrend(), \",\"))"),
            @Mapping(target = "produceNgYield",
                    expression = "java(cn.hutool.core.util.StrUtil.split(doObj.getProduceNgYield(), \",\"))")
    })
    ProductionKanbanEntity doToEntity(ProductionKanbanDO doObj);

    @Override
    @Mappings({
            @Mapping(target = "equipmentYieldWarning",
                    expression = "java(java.lang.String.join(\",\", productionKanbanEntity.getEquipmentYieldWarning()))"),
            @Mapping(target = "equipmentOutput",
                    expression = "java(java.lang.String.join(\",\", productionKanbanEntity.getEquipmentOutput()))"),
            @Mapping(target = "equipmentNgTrend",
                    expression = "java(java.lang.String.join(\",\", productionKanbanEntity.getEquipmentNgTrend()))"),
            @Mapping(target = "produceOutputTrend",
                    expression = "java(java.lang.String.join(\",\", productionKanbanEntity.getProduceOutputTrend()))"),
            @Mapping(target = "produceNgYield",
                    expression = "java(java.lang.String.join(\",\", productionKanbanEntity.getProduceNgYield()))")
    })
    ProductionKanbanDO entityToDo(ProductionKanbanEntity productionKanbanEntity);

    @Override
    ProductionKanbanOutput entityToOut(ProductionKanbanEntity productionKanbanEntity);

    ProductionKanbanEntity productionKanbanDOAddToEntity(ProductionKanbanAddReq productionKanbanAddReq);

    ProductionKanbanEntity productionKanbanDOEditToEntity(ProductionKanbanEditReq productionKanbanEditReq);

    ProductionKanbanQueryEntity productionKanbanDOQueryToEntity(ProductionKanbanPageQueryReq productionKanbanPageQueryReq);

    @Mappings({
            @Mapping(target = "startTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
            @Mapping(target = "endTime", dateFormat = "yyyy-MM-dd HH:mm:ss"),
    })
    ProductionLineTimeOutput productionlineTimeEntityToOutput(ProductionLineTimeEntity productionLineTimeEntity);

    List<ProductionLineTimeOutput> productionLineEntitiesToOutputList(List<ProductionLineTimeEntity> productionLineTimeEntities);

}