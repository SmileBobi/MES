package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.api.resp.GaugeSpotCheckRecordsOutput;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.GaugeSpotCheckRecordsDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeSpotCheckRecordsConverter extends BatchConverter,EntityDoConverter<GaugeSpotCheckRecordsEntity, GaugeSpotCheckRecordsDO>,
        EntityOutConverter<GaugeSpotCheckRecordsEntity, GaugeSpotCheckRecordsOutput> {

    GaugeSpotCheckQueryEntity gaugeSpotCheckDOQueryToEntity(GaugeSpotCheckPageQueryReq gaugeSpotCheckPageQueryReq);

}