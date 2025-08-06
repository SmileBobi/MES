package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.InspectionReportOutput;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface InspectionReportConverter extends EntityOutConverter<MaterialProduceReportEntity, InspectionReportOutput> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))")
    })
    InspectionReportOutput entityToOut(MaterialProduceReportEntity materialProduceReportEntity);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode(out.getResult()))" ),
            @Mapping(target = "operationTypeDesc", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByType(out.getOperationType()).getDesc())" ),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(out.getUnbindSign()))")
    })
    InspectionReportOutput outDataToOut(InspectionReportOutput out);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode(reportEntity.getResult()))" ),
            @Mapping(target = "operationTypeDesc", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByType(reportEntity.getOperationType()).getDesc())" )
    })
    InspectionReportOutput reportEntityToOutInfo(MaterialProduceReportEntity reportEntity);
}
