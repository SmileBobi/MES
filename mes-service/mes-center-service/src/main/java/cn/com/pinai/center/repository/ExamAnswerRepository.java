
package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.entity.ExamAnswerEntity;
import cn.com.pinai.center.bean.entity.ExamAnswerQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工答题repository接口
 */

public interface ExamAnswerRepository {

    boolean add(ExamAnswerEntity entity);

    boolean edit(ExamQuestionAnswerReq req, ExamAnswerEntity entity);

    boolean delete(String id);

    PageResult<ExamAnswerEntity> pageQuery(ExamAnswerQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    ExamAnswerEntity findByUserIdAndPaperIdAndQuestionId(String userId, String paperId, String questionId);

    List<ExamAnswerEntity> findByUserIdAndPaperId(String userId, String paperId);
}
