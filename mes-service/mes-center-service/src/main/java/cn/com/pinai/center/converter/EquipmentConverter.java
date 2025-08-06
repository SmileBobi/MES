package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.EquipmentCensusReportOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentOutputDetailsOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.user.api.resp.EquipmentOutInfo;
import cn.com.pinai.center.bean.dataobject.EquipmentDO;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EquipmentConverter extends BatchConverter, EntityDoConverter<EquipmentEntity, EquipmentDO>, EntityOutConverter<EquipmentEntity, EquipmentOutInfo> {

    EquipmentEntity addReqToEntity(EquipmentAddReq req);

    EquipmentEntity editReqToEntity(EquipmentEditReq editReq);

    EquipmentQueryEntity queryToEntity(EquipmentQueryReq req);

    @Mappings({
            @Mapping(target = "equipmentId",source = "equipmentEntity.equipmentId"),
            @Mapping(target = "startTime", expression = "java(req.getCreateTimeInterval().get(0))"),
            @Mapping(target = "endTime", expression = "java(req.getCreateTimeInterval().get(1))")
    })
    ReportCensusQueryEntity CQReqToRCQueryEntity(EquipmentEntity equipmentEntity,CensusQueryEntity req);

    EquipmentCensusReportOutInfo entityToCensusOut(EquipmentEntity equipmentEntity);

    CensusQueryEntity CQReqToCensusQueryEntity(CensusQueryReq req);

    EquipmentQueryEntity CQEntityToEQEntity(CensusQueryEntity censusQueryEntity);

    EquipmentOutputQueryEntity EOQueryReqToEOQueryEntity(EquipmentOutputQueryReq param);

    @Mappings({
            @Mapping(target = "startTime",source = "shiftAStartTime"),
            @Mapping(target = "endTime", source = "shiftAEndTime"),
    })
    ReportCensusQueryEntity EOQueryEntityToRCAQueryEntity(EquipmentOutputQueryEntity entity);

//    @Mappings({
//            @Mapping(target = "startTime",expression = "java(cn.com.pinai.core.helper.DateHelper.asDate(entity.getShiftBStartTime()))"),
//            @Mapping(target = "endTime", expression = "java(cn.com.pinai.core.helper.DateHelper.asDate(entity.getShiftBEndTime()))"),
//    })
    @Mappings({
            @Mapping(target = "startTime",source = "shiftBStartTime"),
            @Mapping(target = "endTime", source = "shiftBEndTime"),
    })
    ReportCensusQueryEntity EOQueryEntityToRCBQueryEntity(EquipmentOutputQueryEntity entity);

    @Mappings({
            @Mapping(target = "OK",source = "shiftACensus.okNum"),
            @Mapping(target = "NG", source = "shiftACensus.ngNum"),
    })
    EquipmentOutputDetailsOutInfo RCEntityToOutInfo(ReportCensusEntity shiftACensus);

    EquipmentNgTrendQueryEntity ENTQueryReqToENTQueryEntity(EquipmentNgTrendQueryReq param);
}
