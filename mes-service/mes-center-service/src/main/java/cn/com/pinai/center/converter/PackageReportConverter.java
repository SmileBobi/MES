package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.PackageReportOutInfo;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.PackageReportEntity;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface PackageReportConverter extends EntityOutConverter<MaterialProduceReportEntity, PackageReportOutInfo> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))"),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(materialProduceReportEntity.getUnbindSign()))")
    })
    PackageReportOutInfo entityToOut(MaterialProduceReportEntity materialProduceReportEntity);
}
