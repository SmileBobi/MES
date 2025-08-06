package cn.com.pinai.log.converter;

import cn.com.pinai.log.bean.api.req.UacLogPageQueryReq;
import cn.com.pinai.log.bean.api.resp.UacLogOutput;
import cn.com.pinai.log.bean.dataobject.UacLogDO;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;
import cn.com.pinai.log.bean.es.UacLogEs;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UacLogConverter extends EntityOutConverter<UacLogEntity, UacLogOutput> {

    UacLogQueryEntity uacLogDOQueryToEntity(UacLogPageQueryReq uacLogPageQueryReq);

    @Mappings({
            @Mapping(target = "startTime", expression = "java(uacLogEntity.getStartTime().getTime())"),
            @Mapping(target = "endTime", expression = "java(uacLogEntity.getEndTime().getTime())")
    })
    UacLogEs uacLogEntityToEs(UacLogEntity uacLogEntity);

    @Mappings({
            @Mapping(target = "startTime", expression = "java(new Date(uacLogEs.getStartTime()))"),
            @Mapping(target = "endTime", expression = "java(new Date(uacLogEs.getEndTime()))")
    })
    UacLogEntity uacLogEsToEntity(UacLogEs uacLogEs);

    UacLogDO entityToDo(UacLogEntity uacLogEntity);
}