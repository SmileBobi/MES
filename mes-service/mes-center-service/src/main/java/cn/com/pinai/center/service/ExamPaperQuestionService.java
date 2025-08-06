
package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ExamPaperQuestionEntity;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目Service接口
 */
public interface ExamPaperQuestionService {

    boolean add(ExamPaperQuestionEntity entity);

    boolean edit(ExamPaperQuestionEntity entity);

    boolean delete(String id);

}
