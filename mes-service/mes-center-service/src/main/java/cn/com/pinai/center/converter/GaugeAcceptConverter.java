package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeAcceptAddReq;
import cn.com.pinai.center.bean.api.req.GaugeAcceptPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeAddReq;
import cn.com.pinai.center.bean.api.req.GaugeReviewReq;
import cn.com.pinai.center.bean.api.resp.GaugeAcceptOutput;
import cn.com.pinai.center.bean.api.resp.GaugeReviewOutput;
import cn.com.pinai.center.bean.dataobject.GaugeAcceptDO;
import cn.com.pinai.center.bean.dataobject.GaugeReviewDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeAcceptConverter extends BatchConverter,EntityDoConverter<GaugeAcceptEntity, GaugeAcceptDO>,
        EntityOutConverter<GaugeAcceptEntity, GaugeAcceptOutput> {

    GaugeAcceptQueryEntity gaugeAcceptDOQueryToEntity(GaugeAcceptPageQueryReq gaugeAcceptPageQueryReq);
    GaugeAcceptAddEntity gaugeDOAddToEntity(GaugeAcceptAddReq gaugeAcceptAddReq);
}