package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoGaugeAddReq;
import cn.com.pinai.center.bean.api.req.TcoGaugeEditReq;
import cn.com.pinai.center.bean.api.req.TcoGaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeOutput;
import cn.com.pinai.center.bean.dataobject.TcoGaugeDO;
import cn.com.pinai.center.bean.entity.TcoGaugeEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoGaugeConverter extends BatchConverter,EntityDoConverter<TcoGaugeEntity, TcoGaugeDO>,
        EntityOutConverter<TcoGaugeEntity, TcoGaugeOutput> {

    TcoGaugeEntity gaugeDOAddToEntity(TcoGaugeAddReq gaugeAddReq);

    TcoGaugeEntity gaugeDOEditToEntity(TcoGaugeEditReq gaugeEditReq);

    TcoGaugeQueryEntity gaugeDOQueryToEntity(TcoGaugePageQueryReq gaugePageQueryReq);

}