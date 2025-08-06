package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProductionErrorCensusReq;
import cn.com.pinai.center.bean.entity.ProductionErrorCensusEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.center.bean.api.resp.ProductionErrorOutput;
import cn.com.pinai.center.bean.api.req.ProductionErrorAddReq;
import cn.com.pinai.center.bean.api.req.ProductionErrorEditReq;
import cn.com.pinai.center.bean.dataobject.ProductionErrorDO;
import cn.com.pinai.center.bean.api.req.ProductionErrorPageQueryReq;
import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProductionErrorConverter extends EntityDoConverter<ProductionErrorEntity, ProductionErrorDO>,
        EntityOutConverter<ProductionErrorEntity, ProductionErrorOutput> {

    ProductionErrorEntity productionErrorDOAddToEntity(ProductionErrorAddReq productionErrorAddReq);

    ProductionErrorEntity productionErrorDOEditToEntity(ProductionErrorEditReq productionErrorEditReq);

    ProductionErrorQueryEntity productionErrorDOQueryToEntity(ProductionErrorPageQueryReq productionErrorPageQueryReq);

    @Mappings({
            @Mapping(target = "startTime", source = "statisticsStartTime"),
            @Mapping(target = "endTime", source = "statisticsEndTime"),
    })
    ProductionErrorCensusEntity ErrorCensusReqToEntity(ProductionErrorCensusReq params);
}