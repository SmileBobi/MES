package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoFeedingPrintRecordAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingPrintRecordQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingPrintRecordOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoFeedingPrintRecordDO;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoFeedingPrintRecordConverter extends EntityDoConverter<TcoFeedingPrintRecordEntity, TcoFeedingPrintRecordDO>, EntityOutConverter<TcoFeedingPrintRecordEntity, TcoFeedingPrintRecordOutInfo> {

    TcoFeedingPrintRecordEntity addReqToFeeding(TcoFeedingPrintRecordAddReq feedingAddReq);

    TcoFeedingPrintRecordQueryEntity feedingQueryToEntity(TcoFeedingPrintRecordQueryReq feedingQueryReq);

}
