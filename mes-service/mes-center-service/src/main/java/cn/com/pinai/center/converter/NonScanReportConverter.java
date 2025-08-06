package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.dataobject.NonScanReportDo;
import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NonScanReportConverter extends EntityDoConverter<NonScanReportEntity, NonScanReportDo> {
}
