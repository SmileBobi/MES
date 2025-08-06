package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.AppearanceCheckAddReq;
import cn.com.pinai.center.bean.api.req.AppearanceCheckEditReq;
import cn.com.pinai.center.bean.api.req.AppearanceCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.AppearanceCheckOutput;
import cn.com.pinai.center.bean.api.resp.PreProcessTraceabilityOutInfo;
import cn.com.pinai.center.bean.dataobject.AppearanceCheckDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface AppearanceCheckConverter extends EntityDoConverter<AppearanceCheckEntity, AppearanceCheckDO>,
        EntityOutConverter<AppearanceCheckEntity, AppearanceCheckOutput> {

    AppearanceCheckEntity appearanceCheckDOAddToEntity(AppearanceCheckAddReq appearanceCheckAddReq);

    AppearanceCheckEntity appearanceCheckDOEditToEntity(AppearanceCheckEditReq appearanceCheckEditReq);

    AppearanceCheckQueryEntity appearanceCheckDOQueryToEntity(AppearanceCheckPageQueryReq appearanceCheckPageQueryReq);

    PreProcessTraceabilityOutInfo appearanceCheckEntityToOutInfo(AppearanceCheckEntity entity);

    @Mappings({
            @Mapping(source = "productionLine", target = "productionLineId"),
            @Mapping(source = "classes", target = "shift"),
            @Mapping(source = "filmApplicationLabel", target = "turnoverLabel")
    })
    PreProcessTraceabilityOutInfo punchShapeEntityToOutInfo(PunchShapeEntity punchShapeEntity);

    @Mappings({
            @Mapping(source = "productionLine", target = "productionLineId"),
            @Mapping(source = "classes", target = "shift"),
            @Mapping(source = "filmApplicationLabel", target = "turnoverLabel")
    })
    PreProcessTraceabilityOutInfo ospEntityToOutInfo(OspEntity ospEntity);

    @Mappings({
            @Mapping(source = "productionLine", target = "productionLineId"),
            @Mapping(source = "classes", target = "shift"),
            @Mapping(source = "filmApplicationLabel", target = "turnoverLabel")
    })
    PreProcessTraceabilityOutInfo hotPressingEntityToOutInfo(HotPressingEntity hotPressingEntity);

    @Mappings({
            @Mapping(source = "productionLine", target = "productionLineId"),
            @Mapping(source = "classes", target = "shift"),
    })
    PreProcessTraceabilityOutInfo filmApplicationEntityToOutInfo(FilmApplicationEntity filmApplicationEntity);

    @Mappings({
            @Mapping(source = "deviceCode", target = "equipmentId"),
            @Mapping(source = "productionLine", target = "productionLineId"),
    })
    PreProcessTraceabilityOutInfo piRecordsEntityToOutInfo(PiRecordsEntity piPositiveLabelRecordEntity);

    @Mappings({
            @Mapping(source = "deviceCode", target = "equipmentId"),
            @Mapping(source = "productionLine", target = "productionLineId"),
    })
    PreProcessTraceabilityOutInfo cuRecordsEntityToOutInfo(CuRecordsEntity cuRecordsEntity);
}