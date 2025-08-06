package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.C0015LabelAddReq;
import cn.com.pinai.center.bean.api.req.C0015LabelQueryReq;
import cn.com.pinai.center.bean.api.req.GaugeSheetQueryReq;
import cn.com.pinai.center.bean.api.resp.C0015LabelOutInfo;
import cn.com.pinai.center.bean.api.resp.GaugeSheetOutInfo;
import cn.com.pinai.center.bean.dataobject.C0015LabelDO;
import cn.com.pinai.center.bean.dataobject.GaugeSheetDO;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GaugeSheetConverter extends EntityDoConverter<GaugeSheetEntity, GaugeSheetDO>, EntityOutConverter<GaugeSheetEntity, GaugeSheetOutInfo> {


    GaugeSheetQueryEntity queryToEntity(GaugeSheetQueryReq queryReq);

}
