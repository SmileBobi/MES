package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ExamQuestionBankAddReq;
import cn.com.pinai.center.bean.api.req.ExamQuestionBankEditReq;
import cn.com.pinai.center.bean.api.req.ExamQuestionBankPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamQuestionBankOutInfo;
import cn.com.pinai.center.bean.dataobject.ExamQuestionBankDO;
import cn.com.pinai.center.bean.entity.ExamChoiceQuestionDataEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExamQuestionBankConverter extends EntityDoConverter<ExamQuestionBankEntity, ExamQuestionBankDO>, EntityOutConverter<ExamQuestionBankEntity, ExamQuestionBankOutInfo> {

    ExamQuestionBankEntity addToEntity(ExamQuestionBankAddReq addReq);

    ExamQuestionBankEntity editToEntity(ExamQuestionBankEditReq req);

    ExamQuestionBankQueryEntity queryToEntity(ExamQuestionBankPageQueryReq queryReq);

    ExamQuestionBankEntity questionImportToEntity(ExamChoiceQuestionDataEntity examChoiceQuestionDataEntity);
}
