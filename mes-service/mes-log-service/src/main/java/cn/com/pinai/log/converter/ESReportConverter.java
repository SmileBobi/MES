package cn.com.pinai.log.converter;

import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.log.bean.api.req.UacLogPageQueryReq;
import cn.com.pinai.log.bean.api.resp.ESReportOutInfo;
import cn.com.pinai.log.bean.api.resp.UacLogOutput;
import cn.com.pinai.log.bean.entity.ESReportEntity;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;
import cn.com.pinai.log.bean.es.MaterialProduceReportEs;
import cn.com.pinai.log.bean.es.UacLogEs;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ESReportConverter extends EntityOutConverter<MaterialProduceReportEntity, ESReportOutInfo> {

    UacLogQueryEntity uacLogDOQueryToEntity(UacLogPageQueryReq uacLogPageQueryReq);


    @Mappings({
            @Mapping(target = "newRecord", expression = "java(materialProduceReportEs.getNewRecord().equals(1))"),
    })
    MaterialProduceReportEntity materialProduceReportEsToEntity(MaterialProduceReportEs materialProduceReportEs);
}