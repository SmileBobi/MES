package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoFactoryLabelPrintAddReq;
import cn.com.pinai.center.bean.api.req.TcoFactoryLabelPrintQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFactoryLabelPrintOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoFactoryLabelPrintDO;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TcoFactoryLabelPrintConverter extends EntityDoConverter<TcoFactoryLabelPrintEntity, TcoFactoryLabelPrintDO>, EntityOutConverter<TcoFactoryLabelPrintEntity, TcoFactoryLabelPrintOutInfo> {

    TcoFactoryLabelPrintEntity addReqToTcoFactoryLabelPrint(TcoFactoryLabelPrintAddReq tcoFactoryLabelPrintReq);

    TcoFactoryLabelPrintQueryEntity tcoFactoryLabelPrintQueryToEntity(TcoFactoryLabelPrintQueryReq req);

}
