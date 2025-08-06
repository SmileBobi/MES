package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.LaserReportOutput;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface LaserReportConverter extends EntityOutConverter<MaterialProduceReportEntity, LaserReportOutput> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))")
    })
    LaserReportOutput entityToOut(MaterialProduceReportEntity materialProduceReportEntity);
}
