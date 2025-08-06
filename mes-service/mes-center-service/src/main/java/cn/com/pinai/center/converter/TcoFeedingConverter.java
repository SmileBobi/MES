package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoFeedingAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingQueryReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoFeedingDO;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoFeedingConverter extends EntityDoConverter<TcoFeedingEntity, TcoFeedingDO>, EntityOutConverter<TcoFeedingEntity, TcoFeedingOutInfo> {

    TcoFeedingEntity addReqToFeeding(TcoFeedingAddReq feedingAddReq);

    TcoFeedingEntity updateReqToFeeding(TcoFeedingUpdateReq feedingUpdateReq);

    TcoFeedingQueryEntity feedingQueryToEntity(TcoFeedingQueryReq feedingQueryReq);

}
