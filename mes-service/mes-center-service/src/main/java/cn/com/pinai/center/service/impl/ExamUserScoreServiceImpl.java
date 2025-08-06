
package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.UserExamResponseCode;
import cn.com.pinai.center.repository.ExamPaperQuestionRepository;
import cn.com.pinai.center.repository.ExamUserScoreRepository;
import cn.com.pinai.center.service.ExamUserScoreService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工成绩service接口实现类
 */

@Service
public class ExamUserScoreServiceImpl implements ExamUserScoreService {

    @Resource
    private ExamUserScoreRepository repository;
    @Resource
    private ExamPaperQuestionRepository paperQuestionRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(ExamUserScoreEntity entity) {
        return repository.add(entity);
    }

    @Override
    public boolean edit(ExamUserScoreEntity entity) {
        return repository.edit(entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }


    @Override
    public ExamPaperUserPreviewEntity viewPaper(String userId, String paperId) {
        ExamUserScoreEntity examUserScoreEntity = repository.getOneByIds(userId, paperId);
        Assert.notNull(examUserScoreEntity, UserExamResponseCode.USER_SCORE_NOT_EXIST, userId, paperId);
        // 加载试卷
        List<ExamPaperAnsweredQuestionDetailEntity> questionDetails = paperQuestionRepository.getAnsweredQuestionDetailByPaperId(userId, paperId);
        questionDetails.forEach(detail -> {
            if ("2".equals(detail.getQuestionType()) && StrUtil.isNotEmpty(detail.getAnswerContent())) {
                // 如果是选择题 answerContents赋值为answerContent用&分割
                detail.setAnswerContents(Arrays.asList(detail.getAnswerContent().split("&")));
            }
        });
        Map<String, List<ExamPaperAnsweredQuestionDetailEntity>> questionDetailMaps = questionDetails.stream().collect(Collectors.groupingBy(ExamPaperQuestionDetailEntity::getQuestionType));
        ExamPaperUserPreviewEntity previewEntity = new ExamPaperUserPreviewEntity();
        previewEntity.setQuestionDetailMaps(questionDetailMaps);
        return previewEntity;
    }

    @Override
    public PageResult<ExamUserScoreEntity> pageQuery(ExamUserScoreQueryEntity queryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ExamUserScoreEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }
}
