package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.FactoryAddReq;
import cn.com.pinai.center.bean.api.req.FactoryQueryReq;
import cn.com.pinai.center.bean.api.req.FactoryUpdateReq;
import cn.com.pinai.center.bean.dataobject.FactoryDo;
import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.center.bean.entity.FactoryQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.resp.FactoryOutInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FactoryConverter extends EntityDoConverter<FactoryEntity, FactoryDo>, EntityOutConverter<FactoryEntity, FactoryOutInfo> {

    FactoryConverter INSTANCE = Mappers.getMapper(FactoryConverter.class);

    FactoryQueryEntity reqToFactoryQueryEntity(FactoryQueryReq factoryQueryReq);

    FactoryEntity factoryAddReqToEntity(FactoryAddReq factoryAddReq);

    FactoryEntity factoryUpdateReqToEntity(FactoryUpdateReq factoryUpdateReq);
}
