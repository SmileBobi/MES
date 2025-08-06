package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.C0001LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0001LabelQueryReq;
import cn.com.pinai.center.bean.api.req.C0015LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0015LabelQueryReq;
import cn.com.pinai.center.bean.api.resp.C0001LabelOutInfo;
import cn.com.pinai.center.bean.api.resp.C0015LabelOutInfo;
import cn.com.pinai.center.bean.dataobject.C0001LabelDO;
import cn.com.pinai.center.bean.dataobject.C0015LabelDO;
import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface C0015LabelConverter extends EntityDoConverter<C0015LabelEntity, C0015LabelDO>, EntityOutConverter<C0015LabelEntity, C0015LabelOutInfo> {

    C0015LabelEntity addReqToC0015LabelEntity(C0015LabelAddReq req);

    C0015LabelQueryEntity queryToEntity(C0015LabelQueryReq queryReq);

}
