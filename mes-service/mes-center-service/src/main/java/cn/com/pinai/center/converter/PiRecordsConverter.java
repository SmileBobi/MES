package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PiRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PiRecordsOutInfo;
import cn.com.pinai.center.bean.dataobject.TPiRecords;
import cn.com.pinai.center.bean.entity.PiRecordsEntity;
import cn.com.pinai.center.bean.entity.PiRecordsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PiRecordsConverter extends EntityDoConverter<PiRecordsEntity, TPiRecords>, EntityOutConverter<PiRecordsEntity, PiRecordsOutInfo> {


    PiRecordsQueryEntity piRecordsQueryToEntity(PiRecordsPageQueryReq piRecordsPageQueryReq);

}
