
package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ExamPaperQuestionDO;
import cn.com.pinai.center.bean.entity.ExamPaperAnsweredQuestionDetailEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionDetailEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionScoreDetailEntity;
import cn.com.pinai.center.converter.ExamPaperQuestionConverter;
import cn.com.pinai.center.mapper.ExamPaperQuestionMapper;
import cn.com.pinai.center.repository.ExamPaperQuestionRepository;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目Repository实现类
 */
@Repository
public class ExamPaperQuestionRepositoryImpl extends ServiceImpl<ExamPaperQuestionMapper, ExamPaperQuestionDO> implements ExamPaperQuestionRepository {

    @Resource
    private ExamPaperQuestionConverter converter;
    @Resource
    private ExamPaperQuestionMapper mapper;

    @Override
    public boolean add(ExamPaperQuestionEntity entity) {
        ExamPaperQuestionDO entityDO = converter.entityToDo(entity);
        return super.save(entityDO);
    }

    @Override
    public boolean saveBatch(List<ExamPaperQuestionEntity> paperQuestionList) {
        List<ExamPaperQuestionDO> examPaperQuestionDOS = converter.entitiesToDos(paperQuestionList);
        return super.saveBatch(examPaperQuestionDOS);
    }

    @Override
    public boolean edit(ExamPaperQuestionEntity entity) {
        ExamPaperQuestionDO entityDO = converter.entityToDo(entity);
        return super.updateById(entityDO);
    }

    @Override
    public boolean delete(String id) {
        return super.removeById(id);
    }

    @Override
    public int deleteByPaperId(String paperId) {
        return mapper.deleteByPaperId(paperId);
    }

    @Override
    public ExamPaperQuestionEntity getById(Long id) {
        ExamPaperQuestionDO entityDO = super.getById(id);
        return converter.doToEntity(entityDO);
    }

    @Override
    public List<ExamPaperQuestionDetailEntity> getQuestionDetailByPaperId(String paperId) {
        return mapper.getQuestionDetailByPaperId(paperId);
    }

    @Override
    public List<ExamPaperQuestionScoreDetailEntity> getQuestionScoreDetailByPaperId(String paperId) {
        return mapper.getQuestionScoreDetailByPaperId(paperId);
    }

    @Override
    public List<ExamPaperAnsweredQuestionDetailEntity> getAnsweredQuestionDetailByPaperId(String userId, String paperId) {
        return mapper.getAnsweredQuestionDetailByPaperId(userId, paperId);
    }

    @Override
    public List<String> getQuestionIdsByPaperId(String paperId) {
        return mapper.getQuestionIdsByPaperId(paperId);
    }
}
