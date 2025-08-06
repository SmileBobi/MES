package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.dataobject.CustomSwitchDO;
import cn.com.pinai.center.bean.entity.CustomSwitchEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomSwitchConverter extends EntityDoConverter<CustomSwitchEntity, CustomSwitchDO> {

}
