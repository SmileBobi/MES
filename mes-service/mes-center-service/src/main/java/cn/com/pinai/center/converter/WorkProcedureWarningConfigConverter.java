package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.WorkProcedureWarningConfigAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningConfigUpdateReq;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningConfigDo;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningConfigEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.resp.WorkProcedureWarningConfigOutInfo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WorkProcedureWarningConfigConverter extends EntityDoConverter<WorkProcedureWarningConfigEntity, WorkProcedureWarningConfigDo>, EntityOutConverter<WorkProcedureWarningConfigEntity, WorkProcedureWarningConfigOutInfo> {
    WorkProcedureWarningConfigEntity workProcedureWarningConfigAddReqToEntity(WorkProcedureWarningConfigAddReq workProcedureWarningConfigAddReq);

    WorkProcedureWarningConfigEntity workProcedureWarningConfigUpdateReqToEntity(WorkProcedureWarningConfigUpdateReq workProcedureWarningConfigUpdateReq);

}
