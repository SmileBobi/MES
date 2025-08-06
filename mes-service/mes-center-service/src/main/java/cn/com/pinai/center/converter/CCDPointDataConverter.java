package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CCDPointDataPageQueryReq;
import cn.com.pinai.center.bean.api.req.CCDPointDataReq;
import cn.com.pinai.center.bean.api.resp.CCDPointDataOutput;
import cn.com.pinai.center.bean.dataobject.CCDPointDataDO;
import cn.com.pinai.center.bean.entity.CCDPointDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CCDPointDataConverter extends BatchConverter,EntityDoConverter<CCDPointDataEntity, CCDPointDataDO>,
        EntityOutConverter<CCDPointDataEntity, CCDPointDataOutput> {

    CCDPointDataEntity pointDataDOAddToEntity(CCDPointDataReq pointDataAddReq);

    CCDPointDataQueryEntity pointDataDOQueryToEntity(CCDPointDataPageQueryReq CCDPointDataPageQueryReq);

}