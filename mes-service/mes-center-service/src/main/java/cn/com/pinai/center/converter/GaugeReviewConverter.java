package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.api.resp.GaugeReviewOutput;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.GaugeReviewDO;
import cn.com.pinai.center.bean.entity.GaugeBatchEntity;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeReviewEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeReviewConverter extends BatchConverter,EntityDoConverter<GaugeReviewEntity, GaugeReviewDO>,
        EntityOutConverter<GaugeReviewEntity, GaugeReviewOutput> {

    GaugeReviewEntity gaugeReviewReqToEntity(GaugeReviewReq gaugeReviewReq);
}