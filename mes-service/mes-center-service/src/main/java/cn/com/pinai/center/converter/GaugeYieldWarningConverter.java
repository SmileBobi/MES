package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeYieldWarningQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeYieldWarningOutput;
import cn.com.pinai.center.bean.dataobject.GaugeYieldWarningDO;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeYieldWarningQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeYieldWarningConverter extends EntityDoConverter<GaugeYieldWarningEntity, GaugeYieldWarningDO>,
        EntityOutConverter<GaugeYieldWarningEntity, GaugeYieldWarningOutput> {

    GaugeYieldWarningQueryEntity gaugeYieldWarningDOQueryToEntity(GaugeYieldWarningPageQueryReq pageQueryReq);

    GaugeYieldWarningQueryEntity gaugeYieldWarningDOQueryToEntity(GaugeYieldWarningQueryReq queryReq);

}