package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoFeedingRelationAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingRelationQueryReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingRelationUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingRelationOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoFeedingRelationDO;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoFeedingRelationConverter extends EntityDoConverter<TcoFeedingRelationEntity, TcoFeedingRelationDO>, EntityOutConverter<TcoFeedingRelationEntity, TcoFeedingRelationOutInfo> {

    TcoFeedingRelationEntity addReqToFeedingRelation(TcoFeedingRelationAddReq feedingAddReq);

    TcoFeedingRelationEntity updateReqToFeedingRelation(TcoFeedingRelationUpdateReq feedingUpdateReq);

    TcoFeedingRelationQueryEntity feedingRelationQueryToEntity(TcoFeedingRelationQueryReq feedingQueryReq);

}
