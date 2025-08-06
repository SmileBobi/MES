package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;

import cn.com.pinai.center.bean.api.resp.GaugeUpkeepWarningOutput;
import cn.com.pinai.center.bean.dataobject.GaugeUpkeepWarningDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeUpkeepWarningConverter extends BatchConverter,EntityDoConverter<GaugeUpkeepWarningEntity, GaugeUpkeepWarningDO>,
        EntityOutConverter<GaugeUpkeepWarningEntity, GaugeUpkeepWarningOutput> {
    GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningDOQueryToEntity(GaugeUpkeepWarningPageQueryReq pageQueryReq);

}