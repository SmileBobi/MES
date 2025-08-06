package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.FactoryLabelAddReq;
import cn.com.pinai.center.bean.api.req.FactoryLabelPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FactoryLabelOutInfo;
import cn.com.pinai.center.bean.dataobject.FactoryLabelDO;
import cn.com.pinai.center.bean.entity.FactoryLabelEntity;
import cn.com.pinai.center.bean.entity.FactoryLabelQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FactoryLabelConverter
        extends EntityDoConverter<FactoryLabelEntity, FactoryLabelDO>,
        EntityOutConverter<FactoryLabelEntity, FactoryLabelOutInfo> {

    FactoryLabelEntity factoryLabelAddToEntity(FactoryLabelAddReq factoryLabelAddReq);


    FactoryLabelQueryEntity factoryLabelQueryToEntity(FactoryLabelPageQueryReq factoryLabelPageQueryReq);

}
