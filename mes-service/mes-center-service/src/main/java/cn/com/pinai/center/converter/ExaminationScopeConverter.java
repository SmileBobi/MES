package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ExaminationScopeAddReq;
import cn.com.pinai.center.bean.api.req.ExaminationScopeEditReq;
import cn.com.pinai.center.bean.api.req.ExaminationScopePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExaminationScopeOutInfo;
import cn.com.pinai.center.bean.dataobject.ExaminationScopeDO;
import cn.com.pinai.center.bean.entity.ExaminationScopeEntity;
import cn.com.pinai.center.bean.entity.ExaminationScopeQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExaminationScopeConverter extends EntityDoConverter<ExaminationScopeEntity, ExaminationScopeDO>, EntityOutConverter<ExaminationScopeEntity, ExaminationScopeOutInfo> {

    ExaminationScopeEntity addToEntity(ExaminationScopeAddReq addReq);

    ExaminationScopeEntity editToEntity(ExaminationScopeEditReq req);

    ExaminationScopeQueryEntity queryToEntity(ExaminationScopePageQueryReq queryReq);

}
