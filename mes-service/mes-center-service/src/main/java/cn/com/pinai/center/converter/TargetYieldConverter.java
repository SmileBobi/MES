package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldQueryEntity;
import cn.com.pinai.center.bean.api.resp.TargetYieldOutput;
import cn.com.pinai.center.bean.api.req.TargetYieldAddReq;
import cn.com.pinai.center.bean.api.req.TargetYieldEditReq;
import cn.com.pinai.center.bean.dataobject.TargetYieldDO;
import cn.com.pinai.center.bean.api.req.TargetYieldPageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface TargetYieldConverter extends EntityDoConverter<TargetYieldEntity, TargetYieldDO>,
        EntityOutConverter<TargetYieldEntity, TargetYieldOutput> {

    TargetYieldEntity targetYieldDOAddToEntity(TargetYieldAddReq targetYieldAddReq);

    TargetYieldEntity targetYieldDOEditToEntity(TargetYieldEditReq targetYieldEditReq);

    TargetYieldQueryEntity targetYieldDOQueryToEntity(TargetYieldPageQueryReq targetYieldPageQueryReq);

}