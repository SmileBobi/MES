package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.GaugeReportRecordPageQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeReportRecordOutput;
import cn.com.pinai.center.bean.dataobject.GaugeReportRecordDO;
import cn.com.pinai.center.bean.entity.GaugeReportRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeReportRecordQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeReportRecordConverter extends BatchConverter,EntityDoConverter<GaugeReportRecordEntity, GaugeReportRecordDO>,
        EntityOutConverter<GaugeReportRecordEntity, GaugeReportRecordOutput> {

    GaugeReportRecordQueryEntity gaugeReportRecordDOQueryToEntity(GaugeReportRecordPageQueryReq gaugeReportRecordPageQueryReq);

}