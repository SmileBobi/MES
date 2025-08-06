package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.dataobject.AndonDo;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AndonEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AndonConverter extends EntityDoConverter<AndonEntity, AndonDo> {
}
