package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProcessConditionControlAddReq;
import cn.com.pinai.center.bean.api.req.ProcessConditionControlEditReq;
import cn.com.pinai.center.bean.api.req.ProcessConditionControlPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlOutput;
import cn.com.pinai.center.bean.dataobject.ProcessConditionControlDO;
import cn.com.pinai.center.bean.entity.ProcessConditionControlEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProcessConditionControlConverter extends EntityDoConverter<ProcessConditionControlEntity, ProcessConditionControlDO>,
        EntityOutConverter<ProcessConditionControlEntity, ProcessConditionControlOutput> {

    ProcessConditionControlEntity processConditionControlDOAddToEntity(ProcessConditionControlAddReq processConditionControlAddReq);

    ProcessConditionControlEntity processConditionControlDOEditToEntity(ProcessConditionControlEditReq processConditionControlEditReq);

    ProcessConditionControlQueryEntity processConditionControlDOQueryToEntity(ProcessConditionControlPageQueryReq processConditionControlPageQueryReq);

}