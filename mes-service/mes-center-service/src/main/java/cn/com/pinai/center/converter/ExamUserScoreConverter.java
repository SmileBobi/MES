
package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.ExamUserScoreAddReq;
import cn.com.pinai.center.bean.api.req.ExamUserScoreEditReq;
import cn.com.pinai.center.bean.api.req.ExamUserScorePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ExamUserScoreOutInfo;
import cn.com.pinai.center.bean.dataobject.ExamUserScoreDO;
import cn.com.pinai.center.bean.entity.ExamUserScoreEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExamUserScoreConverter extends EntityDoConverter<ExamUserScoreEntity, ExamUserScoreDO>, EntityOutConverter<ExamUserScoreEntity, ExamUserScoreOutInfo> {

    ExamUserScoreEntity addToEntity(ExamUserScoreAddReq addReq);

    ExamUserScoreEntity editToEntity(ExamUserScoreEditReq req);

    ExamUserScoreQueryEntity queryToEntity(ExamUserScorePageQueryReq queryReq);

}
