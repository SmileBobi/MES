package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeMaintenanceRecordAddReq;
import cn.com.pinai.center.bean.api.req.GaugeMaintenanceRecordPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeMaintenanceRecordOutput;
import cn.com.pinai.center.bean.dataobject.GaugeMaintenanceRecordDO;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeMaintenanceRecordConverter extends EntityDoConverter<GaugeMaintenanceRecordEntity, GaugeMaintenanceRecordDO>,
        EntityOutConverter<GaugeMaintenanceRecordEntity, GaugeMaintenanceRecordOutput> {

    GaugeMaintenanceRecordEntity gaugeMaintenanceRecordDOAddToEntity(GaugeMaintenanceRecordAddReq gaugeMaintenanceRecordAddReq);

    GaugeMaintenanceRecordQueryEntity gaugeMaintenanceRecordPageQueryReqDOQueryToEntity(GaugeMaintenanceRecordPageQueryReq gaugeMaintenanceRecordPageQueryReq);

}