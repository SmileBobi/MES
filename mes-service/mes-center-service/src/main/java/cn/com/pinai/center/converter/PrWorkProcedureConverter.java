package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureQueryEntity;
import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.api.req.PrWorkProcedureAddReq;
import cn.com.pinai.center.bean.api.req.PrWorkProcedureEditReq;
import cn.com.pinai.center.bean.dataobject.PrWorkProcedureDO;
import cn.com.pinai.center.bean.api.req.PrWorkProcedureQueryReq;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PrWorkProcedureConverter extends EntityDoConverter<PrWorkProcedureEntity, PrWorkProcedureDO>,
        EntityOutConverter<PrWorkProcedureEntity, PrWorkProcedureOutput> {

    PrWorkProcedureEntity prWorkProcedureDOAddToEntity(PrWorkProcedureAddReq tPrWorkProcedureAddReq);

    PrWorkProcedureEntity prWorkProcedureDOEditToEntity(PrWorkProcedureEditReq tPrWorkProcedureEditReq);

    PrWorkProcedureQueryEntity prWorkProcedureDOQueryToEntity(PrWorkProcedureQueryReq tPrWorkProcedureQueryReq);

    PrWorkProcedureEntity editReqToEntity(PrWorkProcedureEditReq prWorkProcedureEditReq);

    List<WorkProcedureOutInfo> entitiesToInfos(List<PrWorkProcedureEntity> prWorkProcedureEntities);
}