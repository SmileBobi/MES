package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.OspAddReq;
import cn.com.pinai.center.bean.api.req.OspPageQueryReq;
import cn.com.pinai.center.bean.api.resp.OspOutput;
import cn.com.pinai.center.bean.dataobject.OspDO;
import cn.com.pinai.center.bean.entity.OspEntity;
import cn.com.pinai.center.bean.entity.OspQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OspConverter extends EntityDoConverter<OspEntity, OspDO>, EntityOutConverter<OspEntity, OspOutput> {

    OspEntity addToEntity(OspAddReq addReq);

    OspQueryEntity queryToEntity(OspPageQueryReq pageQueryReq);

}
