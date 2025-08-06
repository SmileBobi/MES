package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.C0002LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0002LabelQueryReq;
import cn.com.pinai.center.bean.api.resp.C0002LabelOutInfo;
import cn.com.pinai.center.bean.dataobject.C0002LabelDO;
import cn.com.pinai.center.bean.entity.C0002LabelEntity;
import cn.com.pinai.center.bean.entity.C0002LabelQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface C0002LabelConverter extends EntityDoConverter<C0002LabelEntity, C0002LabelDO>, EntityOutConverter<C0002LabelEntity, C0002LabelOutInfo> {

    C0002LabelEntity addReqToC0002LabelEntity(C0002LabelAddReq req);

    C0002LabelQueryEntity queryToEntity(C0002LabelQueryReq queryReq);

}
