package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.CodeCheckAddReq;
import cn.com.pinai.center.bean.api.req.CodeCheckEditReq;
import cn.com.pinai.center.bean.api.req.CodeCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CodeCheckOutput;
import cn.com.pinai.center.bean.dataobject.CodeCheckDO;
import cn.com.pinai.center.bean.entity.CodeCheckEntity;
import cn.com.pinai.center.bean.entity.CodeCheckQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CodeCheckConverter extends EntityDoConverter<CodeCheckEntity, CodeCheckDO>,
        EntityOutConverter<CodeCheckEntity, CodeCheckOutput> {

    CodeCheckEntity codeCheckDOAddToEntity(CodeCheckAddReq codeCheckAddReq);

    CodeCheckEntity codeCheckDOEditToEntity(CodeCheckEditReq codeCheckEditReq);

    CodeCheckQueryEntity codeCheckDOQueryToEntity(CodeCheckPageQueryReq codeCheckPageQueryReq);

}