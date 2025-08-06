package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.GaugeUpkeepItemsAddReq;
import cn.com.pinai.center.bean.api.req.GaugeUpkeepItemsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeUpkeepItemsOutput;
import cn.com.pinai.center.bean.dataobject.GaugeUpkeepItemsDO;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeUpkeepItemsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeUpkeepItemsConverter extends EntityDoConverter<GaugeUpkeepItemsEntity, GaugeUpkeepItemsDO>,
        EntityOutConverter<GaugeUpkeepItemsEntity, GaugeUpkeepItemsOutput> {

    GaugeUpkeepItemsEntity gaugeUpkeepItemsDOAddToEntity(GaugeUpkeepItemsAddReq gaugeUpkeepItemsAddReq);

    GaugeUpkeepItemsQueryEntity gaugeUpkeepItemsDOQueryToEntity(GaugeUpkeepItemsPageQueryReq gaugeUpkeepItemsPageQueryReq);

}