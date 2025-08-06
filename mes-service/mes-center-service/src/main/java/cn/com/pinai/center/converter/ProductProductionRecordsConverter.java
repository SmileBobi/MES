package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProductProductionRecordsQueryReq;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsEntity;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsQueryEntity;
import cn.com.pinai.center.bean.api.resp.ProductProductionRecordsOutput;
import cn.com.pinai.center.bean.api.req.ProductProductionRecordsAddReq;
import cn.com.pinai.center.bean.api.req.ProductProductionRecordsEditReq;
import cn.com.pinai.center.bean.dataobject.ProductProductionRecordsDO;
import cn.com.pinai.center.bean.api.req.ProductProductionRecordsPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProductProductionRecordsConverter extends EntityDoConverter<ProductProductionRecordsEntity, ProductProductionRecordsDO>,
        EntityOutConverter<ProductProductionRecordsEntity, ProductProductionRecordsOutput> {

    ProductProductionRecordsEntity productProductionRecordsDOAddToEntity(ProductProductionRecordsAddReq productProductionRecordsAddReq);

    ProductProductionRecordsEntity productProductionRecordsDOEditToEntity(ProductProductionRecordsEditReq productProductionRecordsEditReq);

    ProductProductionRecordsQueryEntity productProductionRecordsDOQueryToEntity(ProductProductionRecordsPageQueryReq productProductionRecordsPageQueryReq);

    ProductProductionRecordsQueryEntity productProductionRecordsQueryReqToEntity(ProductProductionRecordsQueryReq productProductionRecordsQueryReq);

}