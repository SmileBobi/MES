    package cn.com.pinai.center.converter;

    import cn.com.pinai.center.bean.api.entity.ProcessConditionControlCheckDataEntity;
    import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsAddReq;
    import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsEditReq;
    import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsPageQueryReq;
    import cn.com.pinai.center.bean.api.resp.ProcessConditionControlRecordsOutInfo;
    import cn.com.pinai.center.bean.dataobject.ProcessConditionControlRecordsDO;
    import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsEntity;
    import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsQueryEntity;
    import cn.com.pinai.service.converter.EntityDoConverter;
    import cn.com.pinai.service.converter.EntityOutConverter;
    import org.mapstruct.Mapper;
    import org.mapstruct.Mapping;
    import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProcessConditionControlRecordsConverter extends EntityDoConverter<ProcessConditionControlRecordsEntity, ProcessConditionControlRecordsDO>,
        EntityOutConverter<ProcessConditionControlRecordsEntity, ProcessConditionControlRecordsOutInfo> {

    ProcessConditionControlRecordsEntity processConditionControlRecordsDOAddToEntity(ProcessConditionControlRecordsAddReq processConditionControlRecordsAddReq);

    ProcessConditionControlRecordsEntity processConditionControlRecordsDOEditToEntity(ProcessConditionControlRecordsEditReq processConditionControlRecordsEditReq);

    ProcessConditionControlRecordsQueryEntity processConditionControlRecordsDOQueryToEntity(ProcessConditionControlRecordsPageQueryReq processConditionControlRecordsPageQueryReq);

    @Mappings({
            @Mapping(target = "materialCode", source = "processConditionControlRecordsEntity.materialCode"),
            @Mapping(target = "orderId", source = "processConditionControlRecordsEntity.orderId"),
            @Mapping(target = "workProcedureCode", source = "processConditionControlRecordsEntity.workProcedureCode"),
            @Mapping(target = "workProcedureName", source = "processConditionControlRecordsEntity.workProcedureName"),
            @Mapping(target = "stationType", source = "processConditionControlRecordsEntity.stationType"),
            @Mapping(target = "verifier", source = "processConditionControlRecordsEntity.verifier"),
            @Mapping(target = "specificationValue", source = "dataEntity.specificationValue"),
            @Mapping(target = "tolerance", source = "dataEntity.tolerance"),
            @Mapping(target = "testData1", source = "dataEntity.testData1"),
            @Mapping(target = "testData2", source = "dataEntity.testData2"),
            @Mapping(target = "description", source = "dataEntity.description"),
            @Mapping(target = "result", source = "dataEntity.result"),
            @Mapping(target = "finalResult", source = "processConditionControlRecordsEntity.finalResult"),
    })
    ProcessConditionControlRecordsDO checkDataToDo(ProcessConditionControlCheckDataEntity dataEntity, ProcessConditionControlRecordsEntity processConditionControlRecordsEntity);

    ProcessConditionControlRecordsQueryEntity queryReqToEntity(ProcessConditionControlRecordsPageQueryReq param);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(entity.getResult()))")
    })
    ProcessConditionControlCheckDataEntity recordsEntityToCheckDataEntity(ProcessConditionControlRecordsEntity entity);
}