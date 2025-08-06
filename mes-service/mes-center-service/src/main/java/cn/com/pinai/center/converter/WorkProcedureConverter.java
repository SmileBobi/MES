package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.WorkProcedureAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureUpdateReq;
import cn.com.pinai.center.bean.dataobject.WorkProcedureDo;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureImportEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportWorkProcedure;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface WorkProcedureConverter extends EntityDoConverter<WorkProcedureEntity, WorkProcedureDo>, EntityOutConverter<WorkProcedureEntity, WorkProcedureOutInfo> {

    WorkProcedureConverter INSTANCE = Mappers.getMapper(WorkProcedureConverter.class);

    WorkProcedureQueryEntity reqToWorkProcedureQueryEntity(WorkProcedureQueryReq workProcedureQueryReq);

    WorkProcedureEntity workProcedureAddReqToEntity(WorkProcedureAddReq workProcedureAddReq);

    WorkProcedureEntity workProcedureUpdateReqToEntity(WorkProcedureUpdateReq workProcedureUpdateReq);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    WorkProcedureImportEntity importDataToEntity(ExcelImportWorkProcedure data);
}
