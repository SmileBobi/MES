package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoInsideFeedingAddReq;
import cn.com.pinai.center.bean.api.req.TcoInsideFeedingQueryReq;
import cn.com.pinai.center.bean.api.req.TcoInsideFeedingUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoInsideFeedingOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoInsideFeedingDO;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoInsideFeedingConverter extends EntityDoConverter<TcoInsideFeedingEntity, TcoInsideFeedingDO>, EntityOutConverter<TcoInsideFeedingEntity, TcoInsideFeedingOutInfo> {

    TcoInsideFeedingEntity addReqToFeeding(TcoInsideFeedingAddReq feedingAddReq);

    TcoInsideFeedingEntity updateReqToFeeding(TcoInsideFeedingUpdateReq feedingUpdateReq);

    TcoInsideFeedingQueryEntity feedingQueryToEntity(TcoInsideFeedingQueryReq feedingQueryReq);

}
