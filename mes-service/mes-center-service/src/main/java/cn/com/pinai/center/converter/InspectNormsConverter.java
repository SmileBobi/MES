package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.InspectNormsAddReq;
import cn.com.pinai.center.bean.api.req.InspectNormsEditReq;
import cn.com.pinai.center.bean.api.req.InspectNormsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectNormsOutput;
import cn.com.pinai.center.bean.dataobject.InspectNormsDO;
import cn.com.pinai.center.bean.entity.InspectNormsEntity;
import cn.com.pinai.center.bean.entity.InspectNormsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InspectNormsConverter extends EntityDoConverter<InspectNormsEntity, InspectNormsDO>,
        EntityOutConverter<InspectNormsEntity, InspectNormsOutput> {

    InspectNormsEntity inspectNormsDOAddToEntity(InspectNormsAddReq inspectNormsAddReq);

    InspectNormsEntity inspectNormsDOEditToEntity(InspectNormsEditReq inspectNormsEditReq);

    InspectNormsQueryEntity inspectNormsDOQueryToEntity(InspectNormsPageQueryReq inspectNormsPageQueryReq);

}