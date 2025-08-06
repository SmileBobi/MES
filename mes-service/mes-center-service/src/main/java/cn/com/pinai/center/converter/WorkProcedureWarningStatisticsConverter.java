package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.WorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsPageQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsQueryReq;
import cn.com.pinai.center.bean.api.resp.WorkProcedureWarningStatisticsOutput;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningStatisticsDo;
import cn.com.pinai.center.bean.entity.WorkProcedureQueryEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.resp.WorkProcedureWarningStatisticsOutInfo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WorkProcedureWarningStatisticsConverter extends EntityDoConverter<WorkProcedureWarningStatisticsEntity, WorkProcedureWarningStatisticsDo>, EntityOutConverter<WorkProcedureWarningStatisticsEntity, WorkProcedureWarningStatisticsOutput> {
    WorkProcedureWarningStatisticsQueryEntity reqToWorkProcedureWarningStatisticsQueryEntity(WorkProcedureWarningStatisticsPageQueryReq workProcedureWarningStatisticsPageQueryReq);

}
