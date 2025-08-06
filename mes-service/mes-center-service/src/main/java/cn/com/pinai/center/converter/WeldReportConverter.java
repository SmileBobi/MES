package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.WeldReportOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface WeldReportConverter extends EntityOutConverter<MaterialProduceReportEntity, WeldReportOutInfo> {

    @Override
    @Mappings({
            @Mapping(target = "resultDesc", expression = "java(cn.com.pinai.center.constant.OkNgEnum.getDescByCode" +
                    "(materialProduceReportEntity.getResult()))"),
            @Mapping(target = "unbindSignDesc", expression = "java(cn.com.pinai.center.constant.UnBindSignEnum.getDescByCode" +
                    "(materialProduceReportEntity.getUnbindSign()))")
    })
    WeldReportOutInfo entityToOut(MaterialProduceReportEntity materialProduceReportEntity);

    ProductWeldReportEntity weldBeforeToWeld(WeldBeforeReportEntity weldBeforeReportEntity);
}
