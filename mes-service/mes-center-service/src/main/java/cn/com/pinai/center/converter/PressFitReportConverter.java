package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.PressFitReportOutput;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface PressFitReportConverter extends EntityOutConverter<MaterialProduceReportEntity, PressFitReportOutput> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))"),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(materialProduceReportEntity.getUnbindSign()))")
    })
    PressFitReportOutput entityToOut(MaterialProduceReportEntity materialProduceReportEntity);
}
