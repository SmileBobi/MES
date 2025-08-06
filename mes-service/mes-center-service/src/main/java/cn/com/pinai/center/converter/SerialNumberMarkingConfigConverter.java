package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.SerialNumberMarkingConfigAddReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingConfigEditReq;
import cn.com.pinai.center.bean.api.req.SerialNumberMarkingConfigPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberMarkingConfigOutput;
import cn.com.pinai.center.bean.dataobject.SerialNumberMarkingConfigDO;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SerialNumberMarkingConfigConverter extends EntityDoConverter<SerialNumberMarkingConfigEntity, SerialNumberMarkingConfigDO>,
        EntityOutConverter<SerialNumberMarkingConfigEntity, SerialNumberMarkingConfigOutput> {

    SerialNumberMarkingConfigQueryEntity serialNumberMarkingConfigDOQueryToEntity(SerialNumberMarkingConfigPageQueryReq pageQueryReq);

    SerialNumberMarkingConfigEntity serialNumberMarkingConfigAddReqToEntity(SerialNumberMarkingConfigAddReq req);

    SerialNumberMarkingConfigEntity serialNumberMarkingConfigEditReqToEntity(SerialNumberMarkingConfigEditReq req);
}