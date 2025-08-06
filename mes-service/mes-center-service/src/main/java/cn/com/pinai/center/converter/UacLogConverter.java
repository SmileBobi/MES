package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.UacLogPageQueryReq;
import cn.com.pinai.center.bean.api.resp.UacLogOutput;
import cn.com.pinai.center.bean.dataobject.UacLogDO;
import cn.com.pinai.center.bean.entity.UacLogEntity;
import cn.com.pinai.center.bean.entity.UacLogQueryEntity;
import cn.com.pinai.center.bean.es.UacLogEs;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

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