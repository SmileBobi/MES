package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProductionLineAddTypeReq;
import cn.com.pinai.center.bean.api.req.ProductionLineEditReq;
import cn.com.pinai.center.bean.api.req.ProductionLineQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionLineOutInfo;
import cn.com.pinai.center.bean.dataobject.ProductionLineDO;
import cn.com.pinai.center.bean.entity.ProductionLineEntity;
import cn.com.pinai.center.bean.entity.ProductionLineQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductionLineConverter extends BatchConverter, EntityDoConverter<ProductionLineEntity, ProductionLineDO>, EntityOutConverter<ProductionLineEntity, ProductionLineOutInfo> {

    ProductionLineEntity addReqToEntity(ProductionLineAddTypeReq addTypeReq);

    ProductionLineEntity editReqToEntity(ProductionLineEditReq editReq);

    ProductionLineQueryEntity queryToEntity(ProductionLineQueryReq req);
}
