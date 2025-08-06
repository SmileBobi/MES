
package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.ExamPaperQuestionEntity;
import cn.com.pinai.center.converter.ExamPaperQuestionConverter;
import cn.com.pinai.center.repository.ExamPaperQuestionRepository;
import cn.com.pinai.center.service.ExamPaperQuestionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目Service实现类
 */

@Service
public class ExamPaperQuestionServiceImpl implements ExamPaperQuestionService {

    @Resource
    private ExamPaperQuestionRepository repository;
    @Resource
    private ExamPaperQuestionConverter converter;

    @Override
    public boolean add(ExamPaperQuestionEntity entity) {
        return repository.add(entity);
    }

    @Override
    public boolean edit(ExamPaperQuestionEntity entity) {
        return repository.edit(entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

}
