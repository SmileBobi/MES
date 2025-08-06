package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.SerialNumberMarkingPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberMarkingOutput;
import cn.com.pinai.center.bean.dataobject.SerialNumberMarkingDO;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SerialNumberMarkingConverter extends EntityDoConverter<SerialNumberMarkingEntity, SerialNumberMarkingDO>,
        EntityOutConverter<SerialNumberMarkingEntity, SerialNumberMarkingOutput> {

    SerialNumberMarkingQueryEntity serialNumberMarkingDOQueryToEntity(SerialNumberMarkingPageQueryReq serialNumberMarkingPageQueryReq);

}