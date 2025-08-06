package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.InspectItemAddReq;
import cn.com.pinai.center.bean.api.req.InspectItemEditReq;
import cn.com.pinai.center.bean.api.req.InspectItemPageQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectItemOutput;
import cn.com.pinai.center.bean.dataobject.InspectItemDO;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectItemQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InspectItemConverter extends EntityDoConverter<InspectItemEntity, InspectItemDO>,
        EntityOutConverter<InspectItemEntity, InspectItemOutput> {

    InspectItemEntity inspectItemDOAddToEntity(InspectItemAddReq inspectItemAddReq);

    InspectItemEntity inspectItemDOEditToEntity(InspectItemEditReq inspectItemEditReq);

    InspectItemQueryEntity inspectItemDOQueryToEntity(InspectItemPageQueryReq inspectItemPageQueryReq);

}