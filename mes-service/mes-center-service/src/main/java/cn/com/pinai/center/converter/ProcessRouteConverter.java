package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ProcessRouteAddReq;
import cn.com.pinai.center.bean.api.req.ProcessRouteEditReq;
import cn.com.pinai.center.bean.api.req.ProcessRoutePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProcessRouteOutput;
import cn.com.pinai.center.bean.dataobject.ProcessRouteDO;
import cn.com.pinai.center.bean.entity.ProcessRouteEditEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteImportEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportProcessRoute;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProcessRouteConverter extends EntityDoConverter<ProcessRouteEntity, ProcessRouteDO>,
        EntityOutConverter<ProcessRouteEntity, ProcessRouteOutput> {

    ProcessRouteEntity processRouteDOAddToEntity(ProcessRouteAddReq processRouteAddReq);

    ProcessRouteEntity processRouteDOEditToEntity(ProcessRouteEditReq tProcessRouteEditReq);

    ProcessRouteQueryEntity processRouteDOQueryToEntity(ProcessRoutePageQueryReq tProcessRoutePageQueryReq);

    ProcessRouteEditEntity processRouteReqToEidtEntity(ProcessRouteEditReq processRouteEditReq);

    ProcessRouteEntity editEntieyToDoEntity(ProcessRouteEditEntity processRouteEditEntity);

    @Mappings({
            @Mapping(source = "userId", target = "createUser")
    })
    ProcessRouteImportEntity importDataToEntity(ExcelImportProcessRoute data);

    List<ProcessRouteImportEntity> importDatasToEntitys(List<ExcelImportProcessRoute> data);

    ProcessRouteEntity importEntityToEntity(ProcessRouteImportEntity processRouteImportEntity);
}