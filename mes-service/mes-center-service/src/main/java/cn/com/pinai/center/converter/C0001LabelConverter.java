package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.C0001LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0001LabelQueryReq;
import cn.com.pinai.center.bean.api.resp.C0001LabelOutInfo;
import cn.com.pinai.center.bean.dataobject.C0001LabelDO;
import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface C0001LabelConverter extends EntityDoConverter<C0001LabelEntity, C0001LabelDO>, EntityOutConverter<C0001LabelEntity, C0001LabelOutInfo> {

    C0001LabelEntity addReqToC0001LabelEntity(C0001LabelAddReq req);

    C0001LabelQueryEntity queryToEntity(C0001LabelQueryReq queryReq);

}
