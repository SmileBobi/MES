package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.UacLogPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ESReportOutInfo;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.UacLogQueryEntity;
import cn.com.pinai.center.bean.es.MaterialProduceReportEs;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ESReportConverter extends EntityOutConverter<MaterialProduceReportEntity, ESReportOutInfo> {

    UacLogQueryEntity uacLogDOQueryToEntity(UacLogPageQueryReq uacLogPageQueryReq);


    @Mappings({
            @Mapping(target = "newRecord", expression = "java(materialProduceReportEs.getNewRecord().equals(1))"),
            @Mapping(target = "unbindSign", expression = "java(materialProduceReportEs.getUnbindSign() == null ? true : materialProduceReportEs.getUnbindSign().equals(0))"),
            @Mapping(target = "repaintSign", expression = "java(materialProduceReportEs.getRepaintSign() == null ? true : materialProduceReportEs.getRepaintSign().equals(0))"),
    })
    MaterialProduceReportEntity materialProduceReportEsToEntity(MaterialProduceReportEs materialProduceReportEs);
}