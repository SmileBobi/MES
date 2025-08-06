
package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ExamPaperAnsweredQuestionDetailEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionDetailEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionScoreDetailEntity;

import java.util.List;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目Repository接口
 */
public interface ExamPaperQuestionRepository {

    boolean add(ExamPaperQuestionEntity entity);

    boolean edit(ExamPaperQuestionEntity entity);

    boolean delete(String id);

    ExamPaperQuestionEntity getById(Long id);

    boolean saveBatch(List<ExamPaperQuestionEntity> paperQuestionList);

    int deleteByPaperId(String paperId);

    List<ExamPaperQuestionDetailEntity> getQuestionDetailByPaperId(String paperId);

    List<ExamPaperQuestionScoreDetailEntity> getQuestionScoreDetailByPaperId(String paperId);

    List<ExamPaperAnsweredQuestionDetailEntity> getAnsweredQuestionDetailByPaperId(String userId, String paperId);

    List<String> getQuestionIdsByPaperId(String paperId);
}
