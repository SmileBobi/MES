package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProductionOrderQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionOrderOutInfo;
import cn.com.pinai.center.bean.api.resp.ProductionOrderPlanOutInfo;
import cn.com.pinai.center.bean.dataobject.ProductionOrderDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportProductionLineOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProductionLineOrderConverter extends BatchConverter, EntityDoConverter<ProductionOrderEntity, ProductionOrderDO>, EntityOutConverter<ProductionOrderEntity, ProductionOrderOutInfo> {

    @Mappings({
            @Mapping(source = "certificateTime", target = "certificateTime", dateFormat = "yyyy-mm-dd"),
            @Mapping(source = " userId", target = "createUser")
    })
    ProductionOrderImportEntity importDataToEntity(ExcelImportProductionLineOrder excelImportProductionLineOrder);

    ProductionOrderQueryEntity pageQueryToEntity(ProductionOrderQueryReq req);

    ProductionOrderPlanEntity orderDoToPlanEntity(ProductionOrderDO orderDO);

    ProductionOrderPlanOutInfo planEntityToOutInfo(ProductionOrderPlanEntity planEntity);

}
