package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeMaintenanceItemsAddReq;
import cn.com.pinai.center.bean.api.req.GaugeMaintenanceItemsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeMaintenanceItemsOutput;
import cn.com.pinai.center.bean.dataobject.GaugeMaintenanceItemsDO;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceItemsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeMaintenanceItemsConverter extends EntityDoConverter<GaugeMaintenanceItemsEntity, GaugeMaintenanceItemsDO>,
        EntityOutConverter<GaugeMaintenanceItemsEntity, GaugeMaintenanceItemsOutput> {

    GaugeMaintenanceItemsEntity gaugeMaintenanceItemsDOAddToEntity(GaugeMaintenanceItemsAddReq gaugeMaintenanceItemsAddReq);

    GaugeMaintenanceItemsQueryEntity gaugeMaintenanceItemsDOQueryToEntity(GaugeMaintenanceItemsPageQueryReq gaugeMaintenanceItemsPageQueryReq);

}