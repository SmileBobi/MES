package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoFeedingConfirmAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingConfirmQueryReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingConfirmUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingConfirmOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoFeedingConfirmDO;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmQueryEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoFeedingConfirmConverter extends EntityDoConverter<TcoFeedingConfirmEntity, TcoFeedingConfirmDO>, EntityOutConverter<TcoFeedingConfirmEntity, TcoFeedingConfirmOutInfo> {

    TcoFeedingConfirmEntity addReqToFeeding(TcoFeedingConfirmAddReq feedingAddReq);

    TcoFeedingConfirmEntity updateReqToFeeding(TcoFeedingConfirmUpdateReq feedingUpdateReq);

    TcoFeedingConfirmQueryEntity feedingQueryToEntity(TcoFeedingConfirmQueryReq feedingQueryReq);

    TcoFeedingConfirmEntity copyFeeding(TcoFeedingEntity newFeedingEntity);
}
