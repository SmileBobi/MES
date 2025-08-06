
package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ExamPaperSubmitReq;
import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.entity.ExamPaperUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 用户试卷service接口
 */

public interface ExamUserService {

    PageResult<ExamUserEntity> pageQuery(ExamUserQueryEntity queryEntity, PageQueryEntity pageQuery);

    ExamPaperUserEntity startExam(String userId, String paperId);

    boolean submitPaper(ExamPaperSubmitReq req);

    String saveAnswerAsync(ExamQuestionAnswerReq req);

    Double getScore(String userId, String paperId);
}
