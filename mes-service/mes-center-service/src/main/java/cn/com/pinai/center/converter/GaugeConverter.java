package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeAddReq;
import cn.com.pinai.center.bean.api.req.GaugeBatchReq;
import cn.com.pinai.center.bean.api.req.GaugeEditReq;
import cn.com.pinai.center.bean.api.req.GaugePageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.entity.GaugeBatchEntity;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeConverter extends BatchConverter,EntityDoConverter<GaugeEntity, GaugeDO>,
        EntityOutConverter<GaugeEntity, GaugeOutput> {

    GaugeEntity gaugeDOAddToEntity(GaugeAddReq gaugeAddReq);

    GaugeEntity gaugeDOEditToEntity(GaugeEditReq gaugeEditReq);

    GaugeQueryEntity gaugeDOQueryToEntity(GaugePageQueryReq gaugePageQueryReq);

    GaugeBatchEntity gaugeBatchToEntity(GaugeBatchReq req);
}