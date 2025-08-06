
package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.resp.ExamPaperQuestionOutInfo;
import cn.com.pinai.center.bean.dataobject.ExamPaperQuestionDO;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目转换器
 */
@Mapper(componentModel = "spring")
public interface ExamPaperQuestionConverter extends EntityDoConverter<ExamPaperQuestionEntity, ExamPaperQuestionDO>, EntityOutConverter<ExamPaperQuestionEntity, ExamPaperQuestionOutInfo> {


}
