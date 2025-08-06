package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.GaugeSpotCheckItemsAddReq;
import cn.com.pinai.center.bean.api.req.GaugeSpotCheckItemsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeSpotCheckItemsOutput;
import cn.com.pinai.center.bean.dataobject.GaugeSpotCheckItemsDO;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckItemsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

;

@Mapper(componentModel = "spring")
public interface GaugeSpotCheckItemsConverter extends EntityDoConverter<GaugeSpotCheckItemsEntity, GaugeSpotCheckItemsDO>,
        EntityOutConverter<GaugeSpotCheckItemsEntity, GaugeSpotCheckItemsOutput> {

    GaugeSpotCheckItemsEntity gaugeSpotCheckItemsDOAddToEntity(GaugeSpotCheckItemsAddReq gaugeSpotCheckItemsAddReq);

    GaugeSpotCheckItemsQueryEntity gaugeSpotCheckItemsDOQueryToEntity(GaugeSpotCheckItemsPageQueryReq gaugeSpotCheckItemsPageQueryReq);

}