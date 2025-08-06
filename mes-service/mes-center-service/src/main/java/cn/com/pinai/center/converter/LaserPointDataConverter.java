package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.dataobject.LaserPointDataDO;
import cn.com.pinai.center.bean.entity.LaserPointDataEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LaserPointDataConverter extends BatchConverter,EntityDoConverter<LaserPointDataEntity, LaserPointDataDO> {

}