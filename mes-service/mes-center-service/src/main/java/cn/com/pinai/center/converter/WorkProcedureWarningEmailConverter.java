package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningEmailUpdateReq;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningEmailDo;

import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningEmailQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.resp.WorkProcedureWarningEmailOutInfo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WorkProcedureWarningEmailConverter extends EntityDoConverter<WorkProcedureWarningEmailEntity, WorkProcedureWarningEmailDo>, EntityOutConverter<WorkProcedureWarningEmailEntity, WorkProcedureWarningEmailOutInfo> {
    WorkProcedureWarningEmailEntity workProcedureWarningEmailAddReqToEntity(WorkProcedureWarningEmailAddReq workProcedureWarningEmailAddReq);

    WorkProcedureWarningEmailEntity workProcedureWarningEmailUpdateReqToEntity(WorkProcedureWarningEmailUpdateReq workProcedureWarningEmailUpdateReq);

    WorkProcedureWarningEmailQueryEntity reqToWorkProcedureWarningEmailQueryEntity(WorkProcedureWarningEmailQueryReq workProcedureWarningEmailQueryReq);
}
