package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.entity.GaugeUpkeepEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepQueryEntity;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepOutput;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepAddReq;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepEditReq;
import cn.com.pinai.center.bean.dataobject.GaugeUpkeepDO;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface GaugeUpkeepConverter extends EntityDoConverter<GaugeUpkeepEntity, GaugeUpkeepDO>,
        EntityOutConverter<GaugeUpkeepEntity, GaugeUpkeepOutput> {

    GaugeUpkeepEntity gaugeUpkeepDOAddToEntity(GaugeUpkeepAddReq gaugeUpkeepAddReq);

    GaugeUpkeepEntity gaugeUpkeepDOEditToEntity(GaugeUpkeepEditReq gaugeUpkeepEditReq);

    GaugeUpkeepQueryEntity gaugeUpkeepDOQueryToEntity(GaugeUpkeepPageQueryReq gaugeUpkeepPageQueryReq);

}