package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.dataobject.MaintenancePersonnelDo;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MaintenancePersonnelConverter extends EntityDoConverter<MaintenancePersonnelEntity, MaintenancePersonnelDo> {
}
