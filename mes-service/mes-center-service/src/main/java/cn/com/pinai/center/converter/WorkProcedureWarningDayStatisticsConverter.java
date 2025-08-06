package cn.com.pinai.center.converter;


import cn.com.pinai.center.bean.api.req.WorkProcedureWarningStatisticsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.WorkProcedureWarningStatisticsOutput;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningDayStatisticsDo;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningStatisticsDo;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningDayStatisticsEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureWarningStatisticsQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WorkProcedureWarningDayStatisticsConverter extends EntityDoConverter<WorkProcedureWarningDayStatisticsEntity, WorkProcedureWarningDayStatisticsDo> {

}
