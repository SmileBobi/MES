package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeAcceptPageQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeEngineerPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeEngineerOutput;
import cn.com.pinai.center.bean.dataobject.GaugeEngineerDO;
import cn.com.pinai.center.bean.entity.GaugeAcceptQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeEngineerConverter extends BatchConverter,EntityDoConverter<GaugeEngineerEntity, GaugeEngineerDO>,
        EntityOutConverter<GaugeEngineerEntity, GaugeEngineerOutput> {
        GaugeEngineerQueryEntity gaugeEngineerDOQueryToEntity(GaugeEngineerPageQueryReq gaugeEngineerPageQueryReq);
}