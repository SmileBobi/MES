
package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ExamUserAddReq;
import cn.com.pinai.center.bean.api.req.ExamUserEditReq;
import cn.com.pinai.center.bean.api.req.ExamUserPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamUserOutInfo;
import cn.com.pinai.center.bean.dataobject.ExamUserDO;
import cn.com.pinai.center.bean.entity.ExamUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExamUserConverter extends EntityDoConverter<ExamUserEntity, ExamUserDO>, EntityOutConverter<ExamUserEntity, ExamUserOutInfo> {

    ExamUserEntity addToEntity(ExamUserAddReq addReq);

    ExamUserEntity editToEntity(ExamUserEditReq req);

    ExamUserQueryEntity queryToEntity(ExamUserPageQueryReq queryReq);

}
