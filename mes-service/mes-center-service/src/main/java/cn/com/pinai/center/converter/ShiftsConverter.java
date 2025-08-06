package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ShiftsMarkingEditReq;
import cn.com.pinai.center.bean.api.req.ShiftsMaterialEditReq;
import cn.com.pinai.center.bean.api.req.ShiftsProductEditReq;
import cn.com.pinai.center.bean.api.resp.ShiftsOutInfo;
import cn.com.pinai.center.bean.dataobject.ShiftsDO;
import cn.com.pinai.center.bean.entity.ShiftsEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ShiftsConverter extends EntityDoConverter<ShiftsEntity, ShiftsDO> {

    List<ShiftsOutInfo> entitiesToOutInfos(List<ShiftsEntity> shiftsEntities);

    ShiftsEntity shiftsMarkingEditReqToEntity(ShiftsMarkingEditReq req);

    ShiftsEntity shiftsProductEditReqToEntity(ShiftsProductEditReq req);

    ShiftsEntity shiftsMaterialEditReqToEntity(ShiftsMaterialEditReq req);
}
