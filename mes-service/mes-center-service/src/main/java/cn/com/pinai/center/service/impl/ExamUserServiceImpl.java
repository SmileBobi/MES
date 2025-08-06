
package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ExamPaperSubmitReq;
import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.UserExamResponseCode;
import cn.com.pinai.center.converter.ExamUserConverter;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.ExamUserService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ExamPaperStatusEnum;
import cn.com.pinai.core.constant.ExamStatusEnum;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.feign.UserFeign;
import cn.com.pinai.user.repository.UserRepository;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 用户试卷service接口实现类
 */

@Service
public class ExamUserServiceImpl implements ExamUserService {

    @Resource
    private ExamUserRepository repository;
    @Resource
    private ExamPaperRepository examPaperRepository;
    @Resource
    private ExamUserScoreRepository userScoreRepository;
    @Resource
    private ExamPaperQuestionRepository paperQuestionRepository;
    @Resource
    private ExamQuestionBankRepository questionBankRepository;
    @Resource
    private UserRepository userRepository;
    @Resource
    private ExamAnswerRepository answerRepository;
    @Resource
    private ExamUserConverter converter;
    @Resource
    private UserFeign userFeign;

    /**
     * 开始考试
     *
     * @param userId
     * @param paperId
     * @return
     */
    @Override
    public ExamPaperUserEntity startExam(String userId, String paperId) {
        ExamPaperEntity paperEntity = examPaperRepository.getOneByPaperId(paperId);
        Assert.notNull(paperEntity, UserExamResponseCode.PAPER_NOT_EXIST, paperId);
        ExamUserEntity examUserEntity = repository.getOneByIds(userId, paperId);
        Assert.notNull(examUserEntity, UserExamResponseCode.PAPER_NOT_EXIST, paperId);
        // 判断考试开始时间是否为空，如果为空就设置当前时间
        if (ObjectUtil.isNull(examUserEntity.getStartTime())) {
            examUserEntity.setStartTime(new Date());
        } else {
            // 如果考试开始时间不为空，判断是否已超时
            Assert.isFalse(examUserEntity.getStartTime().getTime() + paperEntity.getExamDuration() * 60 * 1000 < System.currentTimeMillis(), UserExamResponseCode.EXAM_TIME_OVER);
        }
        // 更新考试状态为进行中
        examUserEntity.setExamStatus(ExamStatusEnum.IN_PROGRESS.getStatus());
        repository.updateExamUserEntity(examUserEntity);
        // 加载试卷
        List<ExamPaperAnsweredQuestionDetailEntity> questionDetails = paperQuestionRepository.getAnsweredQuestionDetailByPaperId(userId, paperId);
        questionDetails.forEach(detail -> {
            if ("2".equals(detail.getQuestionType()) && StrUtil.isNotEmpty(detail.getAnswerContent())) {
                // 如果是选择题 answerContents赋值为answerContent用&分割
                detail.setAnswerContents(Arrays.asList(detail.getAnswerContent().split("&")));
            }
        });
        Map<String, List<ExamPaperAnsweredQuestionDetailEntity>> questionDetailMaps = questionDetails.stream().collect(Collectors.groupingBy(ExamPaperQuestionDetailEntity::getQuestionType));
        ExamPaperUserEntity paperUserEntity = new ExamPaperUserEntity();
        paperUserEntity.setPaperName(paperEntity.getPaperName());
        paperUserEntity.setExamDuration(paperEntity.getExamDuration());
        paperUserEntity.setPaperConfig(paperEntity.getPaperConfig());
        paperUserEntity.setQuestionDetailMaps(questionDetailMaps);
        paperUserEntity.setStartTime(examUserEntity.getStartTime());
        paperUserEntity.setEndTime(examUserEntity.getEndTime());
        return paperUserEntity;
    }

    /**
     * 保存答案
     *
     * @param req
     */
    @Override
    @Async
    public String saveAnswerAsync(ExamQuestionAnswerReq req) {
        // 调用保存答案的逻辑
        return this.saveAnswer(req);
    }

    @Transactional
    public String saveAnswer(ExamQuestionAnswerReq req) {
        ExamPaperEntity paperEntity = examPaperRepository.getOneByPaperId(req.getPaperId());
        if (YesOrNotEnum.YES.getStatus().equals(req.getIsSelect()) && CollectionUtil.isNotEmpty(req.getQuestionResults())) {
            req.setQuestionResult(String.join("&", req.getQuestionResults()));
        }
        // 保存该题目的答案（如果该题目已经有答案，进行更新）
        ExamAnswerEntity answerEntity = answerRepository.findByUserIdAndPaperIdAndQuestionId(req.getUserId(), req.getPaperId(), req.getQuestionId());
        if (ObjectUtil.isNull(answerEntity)) {
            // 新答案
            ExamAnswerEntity newAnswer = new ExamAnswerEntity();
            newAnswer.setUserId(req.getUserId());
            newAnswer.setPaperId(req.getPaperId());
            newAnswer.setQuestionId(req.getQuestionId());
            newAnswer.setAnswerContent(req.getQuestionResult());
            answerRepository.add(newAnswer);
        } else {
            // 更新已有答案
            answerEntity.setAnswerContent(req.getQuestionResult());
            answerRepository.edit(req, answerEntity);
        }

        return paperEntity.getStatus();
    }

    /**
     * 提交试卷
     *
     * @param req
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean submitPaper(ExamPaperSubmitReq req) {
        UserEntity user = userRepository.getByUserId(req.getUserId());
        ExamPaperEntity paperEntity = examPaperRepository.getOneByPaperId(req.getPaperId());
        Assert.notNull(paperEntity, UserExamResponseCode.PAPER_NOT_EXIST, req.getPaperId());
        // 试卷已收卷提交时不做任何操作
        if (paperEntity.getStatus().equals(ExamPaperStatusEnum.ALREADY_COLLECTED.getStatus())) {
            return false;
        }
        // Step 1: 查询用户所有已保存的答案
        List<ExamAnswerEntity> answers = answerRepository.findByUserIdAndPaperId(req.getUserId(), req.getPaperId());

        ExamUserEntity userExam = repository.findByUserIdAndPaperId(req.getUserId(), req.getPaperId());
        // 如果开始时间+考试时长<=当前时间，则自动提交试卷，无需判断所有题目都做完
        if (userExam.getStartTime().getTime() + userExam.getExamDuration() * 60 * 1000 > System.currentTimeMillis()) {
            // 查看是否所有题目都已保存答案
            List<String> questionIds = paperQuestionRepository.getQuestionIdsByPaperId(req.getPaperId());
            for (String questionId : questionIds) {
                boolean hasAnswer = answers.stream().anyMatch(a -> a.getQuestionId().equals(questionId));
                Assert.isTrue(hasAnswer, UserExamResponseCode.NOT_ALL_ANSWERED);
            }
        }

        // Step 2: 遍历试卷的所有题目，计算分数
        List<ExamPaperQuestionScoreDetailEntity> questions = paperQuestionRepository.getQuestionScoreDetailByPaperId(req.getPaperId());
        BigDecimal totalScore = BigDecimal.ZERO;

        for (ExamPaperQuestionScoreDetailEntity question : questions) {
            // 查找用户的答案
            ExamAnswerEntity answer = answers.stream()
                    .filter(a -> a.getQuestionId().equals(question.getQuestionId()))
                    .findFirst().orElse(null);

            // 如果用户答案正确，加分
            if (answer != null && isCorrectAnswer(question, answer)) {
                totalScore = totalScore.add(BigDecimal.valueOf(question.getQuestionScore()));
            }
        }

        // Step 3: 添加员工成绩信息
        this.addExamUserScore(user, paperEntity, totalScore);

        // Step 4: 更新考试状态为“已交卷”
        userExam.setExamStatus(ExamStatusEnum.SUBMITTED.getStatus());
        userExam.setEndTime(new Date());
        return repository.updateExamUserEntity(userExam);
    }

    private boolean isCorrectAnswer(ExamPaperQuestionScoreDetailEntity question, ExamAnswerEntity answer) {
        // 根据题型和正确答案来判断用户答案是否正确
        return question.getQuestionResult().equals(answer.getAnswerContent());
    }

    private void addExamUserScore(UserEntity user, ExamPaperEntity paperEntity, BigDecimal totalScore) {
        // 查询是否有员工成绩信息，有就更细，没有就添加
        ExamUserScoreEntity examUserScoreEntity = userScoreRepository.getOneByIds(user.getUserId(), paperEntity.getPaperId());
        if (ObjectUtil.isNotNull(examUserScoreEntity)) {
            examUserScoreEntity.setScore(totalScore.doubleValue());
            examUserScoreEntity.setExamTime(new Date());
            userScoreRepository.edit(examUserScoreEntity);
        } else {
            examUserScoreEntity = new ExamUserScoreEntity();
            examUserScoreEntity.setUserId(user.getUserId());
            examUserScoreEntity.setUserName(user.getNickname());
            examUserScoreEntity.setPhone(user.getPhone());
            examUserScoreEntity.setPaperId(paperEntity.getPaperId());
            examUserScoreEntity.setPaperName(paperEntity.getPaperName());
            examUserScoreEntity.setScore(totalScore.doubleValue());
            examUserScoreEntity.setExamTime(new Date());
            userScoreRepository.add(examUserScoreEntity);
        }
    }

    @Override
    public PageResult<ExamUserEntity> pageQuery(ExamUserQueryEntity queryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ExamUserEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Double getScore(String userId, String paperId) {
        ExamUserScoreEntity userScoreEntity = userScoreRepository.getScore(userId, paperId);
        Assert.notNull(userScoreEntity, UserExamResponseCode.PAPER_NOT_EXIST, userId, paperId);
        return userScoreEntity.getScore();
    }
}
