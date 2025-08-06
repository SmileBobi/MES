package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.AppearanceReportOutput;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface AppearanceReportConverter extends EntityOutConverter<MaterialProduceReportEntity, AppearanceReportOutput> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))")
    })
    AppearanceReportOutput entityToOut(MaterialProduceReportEntity materialProduceReportEntity);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode(out.getResult()))" ),
            @Mapping(target = "operationTypeDesc", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByType(out.getOperationType()).getDesc())" ),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(out.getUnbindSign()))")
    })
    AppearanceReportOutput outDataToOut(AppearanceReportOutput out);

    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode(reportEntity.getResult()))" ),
            @Mapping(target = "operationTypeDesc", expression = "java(cn.com.pinai.user.enums.CCDOperationTypeEnum.getEnumByType(reportEntity.getOperationType()).getDesc())" )
    })
    AppearanceReportOutput reportEntityToOutInfo(MaterialProduceReportEntity reportEntity);
}
