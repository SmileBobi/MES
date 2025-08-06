package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ModelsAttendanceDetailQueryReq;
import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.ModelsAttendanceQueryEntity;
import cn.com.pinai.center.bean.api.resp.ModelsAttendanceOutput;
import cn.com.pinai.center.bean.api.req.ModelsAttendanceAddReq;
import cn.com.pinai.center.bean.api.req.ModelsAttendanceEditReq;
import cn.com.pinai.center.bean.dataobject.ModelsAttendanceDO;
import cn.com.pinai.center.bean.api.req.ModelsAttendancePageQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ModelsAttendanceConverter extends EntityDoConverter<ModelsAttendanceEntity, ModelsAttendanceDO>,
        EntityOutConverter<ModelsAttendanceEntity, ModelsAttendanceOutput> {

    ModelsAttendanceEntity modelsAttendanceDOAddToEntity(ModelsAttendanceAddReq modelsAttendanceAddReq);

    ModelsAttendanceEntity modelsAttendanceDOEditToEntity(ModelsAttendanceEditReq modelsAttendanceEditReq);

    ModelsAttendanceQueryEntity modelsAttendanceDOQueryToEntity(ModelsAttendancePageQueryReq modelsAttendancePageQueryReq);

    ModelsAttendanceQueryEntity modelsAttendanceDetailQueryReqToEntity(ModelsAttendanceDetailQueryReq modelsAttendanceDetailQueryReq);

}