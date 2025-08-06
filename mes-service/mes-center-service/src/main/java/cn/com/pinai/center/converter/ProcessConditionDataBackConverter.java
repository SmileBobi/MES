package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CuRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CuRecordsOutInfo;
import cn.com.pinai.center.bean.api.resp.ProcessConditionDataBackOutput;
import cn.com.pinai.center.bean.dataobject.TCuRecords;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProcessConditionDataBackConverter extends EntityOutConverter<ProcessConditionDataBackEntity, ProcessConditionDataBackOutput> {


    ProcessConditionDataBackEntity cuRecordsEntityToProcessConditionDataBackEntity(CuRecordsEntity cuRecordsEntity);

    ProcessConditionDataBackEntity piRecordsEntityToProcessConditionDataBackEntity(PiRecordsEntity piRecordsEntity);

    ProcessConditionDataBackEntity filmApplicationEntityToProcessConditionDataBackEntity(FilmApplicationEntity filmApplicationEntity);

    ProcessConditionDataBackEntity hotPressingEntityToProcessConditionDataBackEntity(HotPressingEntity hotPressingEntity);

    ProcessConditionDataBackEntity ospEntityToProcessConditionDataBackEntity(OspEntity ospEntity);

    ProcessConditionDataBackEntity punchShapeEntityToProcessConditionDataBackEntity(PunchShapeEntity punchShapeEntity);

    ProcessConditionDataBackEntity appearanceCheckEntityToProcessConditionDataBackEntity(AppearanceCheckEntity appearanceCheckEntity);


}
