package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.entity.FirstSampleCheckDataEntity;
import cn.com.pinai.center.bean.api.req.FirstSampleReportAddReq;
import cn.com.pinai.center.bean.api.req.FirstSampleReportEditReq;
import cn.com.pinai.center.bean.api.req.FirstSampleReportPageQueryReq;
import cn.com.pinai.center.bean.api.req.FirstSampleReportQueryReq;
import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutInfo;
import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutput;
import cn.com.pinai.center.bean.dataobject.FirstSampleReportDO;
import cn.com.pinai.center.bean.entity.FirstSampleReportEntity;
import cn.com.pinai.center.bean.entity.FirstSampleReportQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface FirstSampleReportConverter extends EntityDoConverter<FirstSampleReportEntity, FirstSampleReportDO>,
        EntityOutConverter<FirstSampleReportEntity, FirstSampleReportOutInfo> {

    FirstSampleReportEntity firstSampleReportDOAddToEntity(FirstSampleReportAddReq firstSampleReportAddReq);

    FirstSampleReportEntity firstSampleReportDOEditToEntity(FirstSampleReportEditReq firstSampleReportEditReq);

    FirstSampleReportQueryEntity firstSampleReportDOQueryToEntity(FirstSampleReportQueryReq firstSampleReportPageQueryReq);

    @Mappings({
            @Mapping(target = "materialCode", source = "firstSampleReportEntity.materialCode"),
            @Mapping(target = "orderId", source = "firstSampleReportEntity.orderId"),
            @Mapping(target = "workProcedureCode", source = "firstSampleReportEntity.workProcedureCode"),
            @Mapping(target = "workProcedureName", source = "firstSampleReportEntity.workProcedureName"),
            @Mapping(target = "modHoleNum", source = "firstSampleReportEntity.modHoleNum"),
            @Mapping(target = "machineCode", source = "firstSampleReportEntity.machineCode"),
            @Mapping(target = "sampleNum", source = "firstSampleReportEntity.sampleNum"),
            @Mapping(target = "material", source = "firstSampleReportEntity.material"),
            @Mapping(target = "verifier", source = "firstSampleReportEntity.verifier"),
            @Mapping(target = "inspectCode", source = "dataEntity.inspectCode"),
            @Mapping(target = "inspectName", source = "dataEntity.inspectName"),
            @Mapping(target = "method", source = "dataEntity.method"),
            @Mapping(target = "norms", source = "dataEntity.norms"),
            @Mapping(target = "testData1", source = "dataEntity.testData1"),
            @Mapping(target = "testData2", source = "dataEntity.testData2"),
            @Mapping(target = "testData3", source = "dataEntity.testData3"),
            @Mapping(target = "testData4", source = "dataEntity.testData4"),
            @Mapping(target = "testData5", source = "dataEntity.testData5"),
            @Mapping(target = "result", source = "dataEntity.result"),
            @Mapping(target = "finalResult", source = "firstSampleReportEntity.finalResult"),
            @Mapping(target = "fileAddress", source = "firstSampleReportEntity.fileAddress"),
    })
    FirstSampleReportDO checkDataToDo(FirstSampleCheckDataEntity dataEntity, FirstSampleReportEntity firstSampleReportEntity);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(entity.getResult()))")
    })
    FirstSampleCheckDataEntity reportEntityToCheckDataEntity(FirstSampleReportEntity entity);
}