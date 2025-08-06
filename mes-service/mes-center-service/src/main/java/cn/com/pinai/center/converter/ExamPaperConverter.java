
package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ExamPaperAddReq;
import cn.com.pinai.center.bean.api.req.ExamPaperEditReq;
import cn.com.pinai.center.bean.api.req.ExamPaperPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamPaperOutInfo;
import cn.com.pinai.center.bean.dataobject.ExamPaperDO;
import cn.com.pinai.center.bean.entity.ExamPaperEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷转换器
 */

@Mapper(componentModel = "spring")
public interface ExamPaperConverter extends EntityDoConverter<ExamPaperEntity, ExamPaperDO>, 
        EntityOutConverter<ExamPaperEntity, ExamPaperOutInfo> {

    ExamPaperEntity addToEntity(ExamPaperAddReq addReq);

    ExamPaperEntity editToEntity(ExamPaperEditReq req);

    ExamPaperQueryEntity queryToEntity(ExamPaperPageQueryReq queryReq);

}
