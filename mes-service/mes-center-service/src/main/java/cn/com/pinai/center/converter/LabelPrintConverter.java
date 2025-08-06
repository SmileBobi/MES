package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.AddLabelPrintReq;
import cn.com.pinai.center.bean.api.req.LabelPrintQueryReq;
import cn.com.pinai.center.bean.api.req.UpdateLabelPrintReq;
import cn.com.pinai.center.bean.api.resp.LabelPrintOutInfo;
import cn.com.pinai.center.bean.dataobject.LabelPrintDO;
import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.center.bean.entity.LabelPrintQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LabelPrintConverter extends EntityDoConverter<LabelPrintEntity, LabelPrintDO>, EntityOutConverter<LabelPrintEntity, LabelPrintOutInfo> {

    LabelPrintEntity addReqToLabelPrint(AddLabelPrintReq labelPrintReq);

    LabelPrintEntity updateReqToLabelPrint(UpdateLabelPrintReq labelPrintReq);

    LabelPrintQueryEntity LabelPrintQueryToEntity(LabelPrintQueryReq req);

}
