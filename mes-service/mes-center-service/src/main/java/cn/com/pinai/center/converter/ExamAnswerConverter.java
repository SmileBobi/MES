
package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ExamAnswerPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamAnswerOutInfo;
import cn.com.pinai.center.bean.dataobject.ExamAnswerDO;
import cn.com.pinai.center.bean.entity.ExamAnswerEntity;
import cn.com.pinai.center.bean.entity.ExamAnswerQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExamAnswerConverter extends EntityDoConverter<ExamAnswerEntity, ExamAnswerDO>, EntityOutConverter<ExamAnswerEntity, ExamAnswerOutInfo> {

    ExamAnswerQueryEntity queryToEntity(ExamAnswerPageQueryReq queryReq);

}
