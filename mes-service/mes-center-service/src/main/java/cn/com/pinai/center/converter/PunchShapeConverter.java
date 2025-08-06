package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PunchShapeAddReq;
import cn.com.pinai.center.bean.api.req.PunchShapePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PunchShapeOutput;
import cn.com.pinai.center.bean.dataobject.PunchShapeDO;
import cn.com.pinai.center.bean.entity.PunchShapeEntity;
import cn.com.pinai.center.bean.entity.PunchShapeQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PunchShapeConverter extends EntityDoConverter<PunchShapeEntity, PunchShapeDO>, EntityOutConverter<PunchShapeEntity, PunchShapeOutput> {

    PunchShapeEntity addToEntity(PunchShapeAddReq addReq);

    PunchShapeQueryEntity queryToEntity(PunchShapePageQueryReq pageQueryReq);

}
