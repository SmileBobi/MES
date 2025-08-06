package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeMaintenanceWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeMaintenanceWarningOutput;
import cn.com.pinai.center.bean.dataobject.GaugeMaintenanceWarningDO;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeMaintenanceWarningConverter extends BatchConverter,EntityDoConverter<GaugeMaintenanceWarningEntity, GaugeMaintenanceWarningDO>,
        EntityOutConverter<GaugeMaintenanceWarningEntity, GaugeMaintenanceWarningOutput> {
    GaugeMaintenanceWarningQueryEntity gaugeMaintenanceWarningDOQueryToEntity(GaugeMaintenanceWarningPageQueryReq pageQueryReq);

}