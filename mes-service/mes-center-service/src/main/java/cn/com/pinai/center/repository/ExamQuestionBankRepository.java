package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ExamPaperQuestionScoreDetailEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface ExamQuestionBankRepository {

    boolean add(ExamQuestionBankEntity entity);

    boolean delete(String id);

    PageResult<ExamQuestionBankEntity> pageQuery(ExamQuestionBankQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    boolean batchAdd(List<ExamQuestionBankEntity> entities);

    List<String> selectQuestionByConditions(String questionType, String scopeId, String machineTypeName, Integer questionCount);

    int countByType(String questionType, String machineTypeName, String scopeId);

    ExamQuestionBankEntity getOneByQuestionId(String questionId);

    ExamPaperQuestionScoreDetailEntity getOneByQuestionIdAndPaperId(String questionId, String paperId);
}
