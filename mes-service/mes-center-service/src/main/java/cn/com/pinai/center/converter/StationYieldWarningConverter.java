package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.StationYieldWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.StationYieldWarningOutput;
import cn.com.pinai.center.bean.dataobject.StationYieldWarningDO;
import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StationYieldWarningConverter extends EntityDoConverter<StationYieldWarningEntity, StationYieldWarningDO>,
        EntityOutConverter<StationYieldWarningEntity, StationYieldWarningOutput> {

    StationYieldWarningQueryEntity stationYieldWarningDOQueryToEntity(StationYieldWarningPageQueryReq pageQueryReq);

}