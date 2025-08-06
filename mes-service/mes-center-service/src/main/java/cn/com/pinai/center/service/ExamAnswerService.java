
package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.entity.ExamAnswerEntity;
import cn.com.pinai.center.bean.entity.ExamAnswerQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工答题service接口
 */

public interface ExamAnswerService {

    boolean add(ExamAnswerEntity entity);

    boolean edit(ExamQuestionAnswerReq req, ExamAnswerEntity entity);

    boolean delete(String id);

    PageResult<ExamAnswerEntity> pageQuery(ExamAnswerQueryEntity queryEntity, PageQueryEntity pageQuery);

}
